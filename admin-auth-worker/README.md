# LCH OS 관리자 이메일 인증 서버 배포

이 서버는 Firebase를 사용하지 않으며 Cloudflare Workers + Workers KV + Resend 이메일 API를 사용하도록 작성되었습니다. Android 6.0.1에서 호출 가능한 HTTPS JSON API입니다.

## 주의
- 이 저장소에는 실제 이메일 주소, API 키, 비밀키를 넣지 마세요.
- 서버는 아직 배포되지 않았습니다. 배포 전까지 앱 인증은 동작하지 않습니다.
- Resend 발송 주소는 Resend에서 소유권 확인(도메인 검증)을 마친 발신 도메인이어야 합니다. 일반 Gmail 주소를 발신 주소로 임의 사용하면 안 됩니다.
- 관리자 수신 주소는 Cloudflare Worker의 ADMIN_EMAIL 비밀 설정에만 등록합니다.
- 앱에 서버 비밀키를 넣지 않습니다.

## 배포 준비
1. Cloudflare 계정에서 Workers KV namespace를 만들고 ID를 복사합니다.
2. 이 폴더의 wrangler.toml에서 REPLACE_WITH_YOUR_KV_NAMESPACE_ID를 실제 ID로 바꿉니다.
3. Resend 계정에서 발신 도메인을 검증하고 API 키를 만듭니다.
4. Worker secret/환경 변수로 아래 값을 설정합니다.
   - ADMIN_EMAIL: 관리자 전용 수신 이메일 주소 1개
   - RESEND_API_KEY: Resend API 키
   - MAIL_FROM: 검증된 발신 주소 (예: LCH OS <security@검증된도메인>)
   - CODE_SECRET: 충분히 긴 무작위 비밀 문자열
   - SESSION_SECRET: 충분히 긴 무작위 비밀 문자열
5. Cloudflare Workers에 배포하고 HTTPS 주소를 확인합니다.

## API
- POST /v1/admin/request-code: { "install_id": "12자 이상 설치 식별자" }
- POST /v1/admin/verify-code: { "install_id": "...", "code": "6자리" }
- POST /v1/admin/session: Authorization: Bearer <session_token>

코드는 5분, 세션은 15분 유효합니다. 코드 발급은 IP 기준 시간당 최대 5회, 코드 검증은 발급 건당 최대 5회입니다. 운영 배포 전에는 Cloudflare WAF/Rate Limiting, 관리자 이메일 복구 절차, KV 기반의 전역/설치별 요청 제한을 추가 검토하세요.

## 앱 연동 상태
이 저장소의 설정 앱은 아직 이 API에 연결되지 않았습니다. Worker URL이 실제 배포된 뒤 Android 앱에 API 주소, 설치 식별자 생성/저장, 요청/검증 화면, HTTPS 통신, 세션 만료 처리를 구현해야 합니다. 이 명세를 실제 배포 완료로 간주하지 마세요.
