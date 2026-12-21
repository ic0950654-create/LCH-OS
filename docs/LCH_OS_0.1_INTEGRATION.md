# LCH OS 0.1 통합 미리보기

## 통합 구조
LCH OS 0.1은 현재 Android 6.0.1(API 23) 기기용 앱 미리보기 모음입니다. 단일 펌웨어나 단일 APK로 합쳐진 운영체제는 아닙니다.

- LCH 홈: 설치된 LCH 앱 미리보기를 패키지 이름으로 실행합니다.
- LCH 설정: Wi-Fi, Bluetooth, 디스플레이, 소리, 저장공간, 배터리, 날짜/시간, 언어, 접근성, 위치, 보안, 계정 설정을 Android 설정 화면으로 엽니다.
- LCH 설정: 테마, 개인정보 보호, 업데이트 센터 미리보기 앱을 실행합니다.
- 업데이트 센터: HTTPS manifest 목록을 읽고, 문제 신고를 기기에 저장한 뒤 설정된 Worker 주소로 전송을 시도합니다.
- 관리자 이메일 인증 및 신고 서버 연결 코드는 준비 단계이며, 사용자가 이메일 설정을 추후로 미루기로 했으므로 현재 서버 배포/도메인 설정은 진행하지 않습니다.

## 통합 미리보기 패키지
GitHub Actions의 LCH OS 0.1 integrated preview pack 워크플로가 33개 앱의 APK를 각각 빌드한 뒤 하나의 ZIP으로 묶습니다.
산출물 이름: LCH-OS-0.1-integrated-preview-pack
ZIP 안에는 앱별 APK와 INSTALL-KO.txt, SHA256SUMS.txt가 들어갑니다.
ZIP은 앱 모음이며 하나의 설치 파일이 아닙니다. 압축을 풀고 필요한 APK를 개별 설치해야 합니다. 홈 화면에서 앱을 열려면 해당 앱 APK도 설치되어 있어야 합니다.

## 서버 연결 설정
관리자 이메일 인증 및 신고 서버는 Cloudflare Worker를 실제 배포한 뒤에만 작동합니다. Worker 배포 전에는 이메일이 발송되지 않고, 실제 신고 데이터도 서버에 도착하지 않습니다.
1. admin-auth-worker/README.md 안내에 따라 Cloudflare KV와 Worker를 준비합니다.
2. Resend에서 발신 도메인을 검증하고 API 키를 Worker secret으로 설정합니다.
3. Worker의 ADMIN_EMAIL, RESEND_API_KEY, MAIL_FROM, CODE_SECRET을 설정하고 배포합니다.
4. LCH 설정 > 관리자 패널에서 Worker의 HTTPS 주소를 저장합니다.
5. LCH 업데이트 센터 > 문제 신고 서버 주소 설정에도 같은 HTTPS 주소를 입력합니다.
6. 등록된 관리자 이메일로 OTP를 요청하고, 받은 코드를 입력해 신고 목록을 확인합니다.
현재 Worker는 네이티브 Android 앱 전용으로 브라우저 Origin 요청을 거부하며 wildcard CORS를 사용하지 않습니다. 앱은 Worker 비밀키를 보관하지 않습니다. 실제 배포 전에는 WAF/요청 제한, 보안 검토 및 실기기 테스트가 필요합니다. 자세한 설정은 docs/ADMIN_SERVER_SETUP_KO.md를 참고하세요.

## 아직 구현/검증되지 않은 항목
- Worker는 코드가 저장소에 있지만 아직 배포되지 않았고, 이메일/신고 실서비스 테스트를 통과하지 않았습니다.
- LCH 홈의 앱 실행은 대상 앱이 기기에 설치된 경우에만 동작합니다.
- 앱 일부는 UI 데모이며 모든 화면이 실제 시스템 기능을 제공하지는 않습니다.
- 업데이트 센터는 manifest 조회와 신고 전송만 지원합니다. 패키지 업데이트 다운로드, 서명/해시 검증, 설치, 롤백은 아직 없습니다.
- Wi-Fi 등의 일부 설정은 LCH 자체 설정이 아니라 Android 기본 설정 화면을 엽니다.
- 앱 통합 ZIP은 ROM이나 펌웨어가 아닙니다. SM-T536에 부팅 이미지나 ROM을 플래시하지 마세요.
- 실제 태블릿 설치 및 기기 동작 검증은 아직 완료되지 않았습니다.
자세한 모듈별 현황과 남은 작업은 docs/PROJECT_STATUS_KO.md를 참고하세요.
