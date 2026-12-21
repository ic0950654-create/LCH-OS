const json = (body, status = 200) =>
  new Response(JSON.stringify(body), {
    status,
    headers: {
      "content-type": "application/json; charset=utf-8",
      ...(env && env.CORS_ORIGIN ? { "access-control-allow-origin": env.CORS_ORIGIN, "vary": "Origin" } : {}),
      "access-control-allow-methods": "GET, POST, OPTIONS",
      "access-control-allow-headers": "content-type, authorization"
    }
  });

const encoder = new TextEncoder();
const hex = bytes => [...new Uint8Array(bytes)].map(b => b.toString(16).padStart(2, "0")).join("");
const categories = new Set(["시스템", "앱", "디자인", "보안", "성능", "네트워크", "호환성"]);

async function hmac(secret, value) {
  const key = await crypto.subtle.importKey("raw", encoder.encode(secret), { name: "HMAC", hash: "SHA-256" }, false, ["sign"]);
  return hex(await crypto.subtle.sign("HMAC", key, encoder.encode(value)));
}
async function sha256(value) {
  return hex(await crypto.subtle.digest("SHA-256", encoder.encode(value)));
}
async function validAdmin(request, env) {
  const auth = request.headers.get("authorization") || "";
  const token = auth.startsWith("Bearer ") ? auth.slice(7) : "";
  if (!token || token.length !== 64) return false;
  return !!(await env.ADMIN_KV.get(`session:${await sha256(token)}`));
}
async function sendCode(env, code) {
  const response = await fetch("https://api.resend.com/emails", {
    method: "POST",
    headers: { "authorization": `Bearer ${env.RESEND_API_KEY}`, "content-type": "application/json" },
    body: JSON.stringify({
      from: env.MAIL_FROM, to: [env.ADMIN_EMAIL], subject: "LCH OS 관리자 인증 코드",
      text: `LCH OS 관리자 인증 코드: ${code}\n이 코드는 5분 동안만 유효하며 한 번만 사용할 수 있습니다.\n본인이 요청하지 않았다면 이 메일을 무시하세요.`
    })
  });
  return response.ok;
}

async function handle(request, env) {
  if (request.method === "OPTIONS") {
    const origin = request.headers.get("Origin");
    if (origin && env.CORS_ORIGIN && origin !== env.CORS_ORIGIN) return new Response(null, { status: 403 });
    const headers = { "access-control-allow-methods": "GET, POST, OPTIONS",
      "access-control-allow-headers": "content-type, authorization", "vary": "Origin" };
    if (origin && env.CORS_ORIGIN) headers["access-control-allow-origin"] = env.CORS_ORIGIN;
    return new Response(null, { headers });
  }
  const requestOrigin = request.headers.get("Origin");
  if (requestOrigin && env.CORS_ORIGIN && requestOrigin !== env.CORS_ORIGIN) return json({ ok: false, error: "origin_not_allowed" }, 403);
  if (!env.ADMIN_KV) return json({ ok: false, error: "server_not_configured" }, 503);

  const path = new URL(request.url).pathname;

  if (path === "/v1/issues" && request.method === "POST") {
    let body;
    try { body = await request.json(); } catch { return json({ ok: false }, 400); }
    const category = String(body.category || "");
    const description = String(body.description || "").trim();
    const installId = String(body.install_id || "");
    if (!categories.has(category) || description.length < 3 || description.length > 1000 ||
        !/^[a-zA-Z0-9_-]{12,100}$/.test(installId)) return json({ ok: false, error: "invalid_report" }, 400);
    const ip = request.headers.get("CF-Connecting-IP") || "unknown";
    const rateKey = `issue-rate:${await sha256(ip)}`;
    const rate = Number(await env.ADMIN_KV.get(rateKey) || "0");
    if (rate >= 10) return json({ ok: false, error: "rate_limited" }, 429);
    await env.ADMIN_KV.put(rateKey, String(rate + 1), { expirationTtl: 3600 });
    const id = crypto.randomUUID();
    const report = { id, category, description, install_id: installId, created_at: new Date().toISOString(), status: "new" };
    await env.ADMIN_KV.put(`issue:${id}`, JSON.stringify(report), { expirationTtl: 7776000 });
    return json({ ok: true, id, status: "received" }, 201);
  }

  if (path === "/v1/admin/issues" && request.method === "GET") {
    if (!(await validAdmin(request, env))) return json({ ok: false, error: "unauthorized" }, 401);
    const page = await env.ADMIN_KV.list({ prefix: "issue:", limit: 100 });
    const reports = [];
    for (const key of page.keys) {
      const item = await env.ADMIN_KV.get(key.name, "json");
      if (item) reports.push(item);
    }
    reports.sort((a, b) => b.created_at.localeCompare(a.created_at));
    return json({ ok: true, reports, truncated: !page.list_complete });
  }

  if (request.method !== "POST") return json({ ok: false }, 405);
  if (!env.ADMIN_EMAIL || !env.RESEND_API_KEY || !env.MAIL_FROM || !env.CODE_SECRET)
    return json({ ok: false, error: "server_not_configured" }, 503);

  let body;
  try { body = await request.json(); } catch { return json({ ok: false }, 400); }

  if (path === "/v1/admin/request-code") {
    const installId = String(body.install_id || "");
    if (!/^[a-zA-Z0-9_-]{12,100}$/.test(installId)) return json({ ok: false }, 400);
    const ip = request.headers.get("CF-Connecting-IP") || "unknown";
    const rateKey = `rate:${await sha256(ip)}`;
    const rate = Number(await env.ADMIN_KV.get(rateKey) || "0");
    if (rate >= 5) return json({ ok: false, error: "rate_limited" }, 429);
    await env.ADMIN_KV.put(rateKey, String(rate + 1), { expirationTtl: 3600 });
    const code = String(crypto.getRandomValues(new Uint32Array(1))[0] % 1000000).padStart(6, "0");
    const digest = await hmac(env.CODE_SECRET, `${installId}:${code}`);
    await env.ADMIN_KV.put(`challenge:${installId}`, JSON.stringify({ digest, attempts: 0, created: Date.now() }), { expirationTtl: 300 });
    const sent = await sendCode(env, code);
    if (!sent) { await env.ADMIN_KV.delete(`challenge:${installId}`); return json({ ok: false, error: "mail_delivery_failed" }, 502); }
    return json({ ok: true, expires_in: 300 });
  }

  if (path === "/v1/admin/verify-code") {
    const installId = String(body.install_id || ""), code = String(body.code || "");
    if (!/^[a-zA-Z0-9_-]{12,100}$/.test(installId) || !/^\d{6}$/.test(code)) return json({ ok: false, error: "invalid_code" }, 400);
    const key = `challenge:${installId}`, challenge = await env.ADMIN_KV.get(key, "json");
    if (!challenge) return json({ ok: false, error: "invalid_or_expired" }, 401);
    challenge.attempts += 1;
    if (challenge.attempts > 5) { await env.ADMIN_KV.delete(key); return json({ ok: false, error: "too_many_attempts" }, 429); }
    const expected = await hmac(env.CODE_SECRET, `${installId}:${code}`);
    if (expected !== challenge.digest) { await env.ADMIN_KV.put(key, JSON.stringify(challenge), { expirationTtl: 300 }); return json({ ok: false, error: "invalid_or_expired" }, 401); }
    await env.ADMIN_KV.delete(key);
    const token = hex(crypto.getRandomValues(new Uint8Array(32)));
    await env.ADMIN_KV.put(`session:${await sha256(token)}`, "1", { expirationTtl: 900 });
    return json({ ok: true, session_token: token, expires_in: 900 });
  }

  if (path === "/v1/admin/session") {
    return (await validAdmin(request, env)) ? json({ ok: true }) : json({ ok: false }, 401);
  }
  return json({ ok: false }, 404);
}
export default { fetch: handle };
