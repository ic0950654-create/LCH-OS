# LCH OS 관리자 이메일 인증 및 문제 신고 서버

이 서버는 Cloudflare Workers + Workers KV + Resend 이메일 API를 사용하는 HTTPS JSON API 예제입니다. Android 6.0.1(API 23)에서도 호출할 수 있도록 일반 HTTPS 요청을 사용합니다.

## 중요 안내
- 서버는 아직 배포되지 않았으며 실제 이메일 발송이나 신고 수신은 동작하지 않습니다.
- 저장소에 실제 이메일 주소, API 키, 비밀키를 올리지 마세요.
- Resend 발신 주소는 소유권 확인을 마친 도메인이어야 합니다.
- 관리자 이메일은 Worker의 ADMIN_EMAIL 설정에만 둡니다.
- 앱 안에 서버 비밀키를 넣지 않습니다.
- 초등학생 사용자는 외부 계정 생성·도메인 설정·결제 여부 확인을 보호자와 함께 진행하세요.

## 배포 준비
1. Cloudflare에서 Workers KV namespace를 만들고 ID를 확인합니다.
2. wrangler.toml의 REPLACE_WITH_YOUR_KV_NAMESPACE_ID를 실제 KV namespace ID로 바꿉니다.
3. Resend에서 발신 도메인을 검증하고 API 키를 만듭니다.
4. Worker 설정에 아래 값을 등록합니다.
   - ADMIN_EMAIL: 관리자 전용 수신 이메일 주소
   - RESEND_API_KEY: Resend API 키
   - MAIL_FROM: 검증된 발신 주소
   - CODE_SECRET: 충분히 긴 무작위 비밀 문자열
5. Cloudflare Worker를 배포하고 HTTPS 주소를 확인합니다.
6. 필요할 때 Worker의 CORS_ORIGIN 변수를 관리자 웹의 정확한 Origin으로 설정합니다. Android 앱 요청은 Origin 헤더를 보내지 않으므로 CORS_ORIGIN 없이도 네이티브 앱에서 호출할 수 있습니다. 공개 웹 관리 화면을 만들 경우에는 반드시 정확한 도메인을 설정하세요.\n7. WAF 및 요청 제한을 설정하고, 배포 후 실제 기기에서 성공/실패 케이스를 시험합니다.

## 관리자 인증 API
- POST /v1/admin/request-code — JSON: { "install_id": "12자 이상 설치 식별자" }
- POST /v1/admin/verify-code — JSON: { "install_id": "...", "code": "6자리" }
- POST /v1/admin/session — Authorization: Bearer <session_token>

인증 코드는 5분, 관리자 세션은 15분 유효합니다. 코드 발급은 IP 기준 시간당 최대 5회, 코드 검증은 발급 건당 최대 5회입니다.

## 문제 신고 API
- POST /v1/issues — JSON: { "install_id": "12자 이상 설치 식별자", "category": "시스템|앱|디자인|보안|성능|네트워크|호환성", "description": "문제 설명" }
- 성공 응답: { "ok": true, "id": "신고 ID", "status": "received" }
- 신고 내용은 KV에 최대 90일 보관하며 IP 기준 시간당 최대 10건을 받습니다.
- GET /v1/admin/issues — Authorization: Bearer <session_token> 필요. 인증된 관리자만 신고 목록을 볼 수 있습니다. 한 번에 최대 100건을 반환합니다.

신고에는 비밀번호, 인증 코드, API 키, 개인 주소 등 민감한 정보를 적지 않도록 앱에서 안내해야 합니다.

## 현재 연동 상태와 제한
- Worker 코드에 관리자 인증 및 신고 접수/조회 API가 작성되어 있습니다.
- Worker는 아직 배포·실서비스 테스트되지 않았습니다.
- 업데이트 센터의 문제 신고 버튼은 현재 기기 내부에만 저장합니다. 위 신고 API로 전송하도록 앱 연동은 아직 되지 않았습니다.
- 관리자 패널 UI도 실제 API 인증/신고 목록 화면과 아직 연결되지 않았습니다.
- 업데이트 목록은 GitHub의 JSON manifest를 읽을 뿐, 패키지 다운로드·전자서명 검증·설치·롤백은 구현되지 않았습니다.
- 브라우저 Origin이 있는 요청은 CORS_ORIGIN과 정확히 일치해야 합니다. 네이티브 Android 앱은 Origin 없이 요청합니다. 공개 웹 관리 화면을 추가할 경우 CORS_ORIGIN을 정확한 도메인으로 지정하세요.
