# LCH OS 앱 카탈로그 및 현재 구현 상태

이 문서는 미리보기 앱과 실제 시스템 기능을 구분하기 위한 목록입니다. APK 빌드 성공은 SM-T536에서의 설치·실행 또는 ROM 통합을 뜻하지 않습니다.

## 미리보기 앱 프로젝트
- 홈: launcher/ — 홈 화면 디자인 프로토타입
- 시스템 UI: systemui-preview/ — 빠른 설정·샘플 알림 미리보기
- 설정: settings-preview/ — 설정 분류 화면
- 확장 설정: system-tools-preview/ — 연결, 디스플레이, 소리, 접근성, 개인정보, 앱, 저장공간, 날짜/시간, 언어/입력, 기기 정보의 Android 설정 진입점
- 파일 관리자: filemanager-preview/
- 갤러리: gallery-preview/
- 음악: music-preview/
- 동영상: video-player-preview/
- 메모: memo-preview/
- 계산기: calculator-preview/
- 시계: clock-preview/
- 달력: calendar-preview/
- 녹음기: recorder-preview/
- 브라우저: browser-preview/
- 앱 센터: appcenter-preview/
- AI 도우미: ai-preview/
- 백업/복원: backup-preview/
- 네트워크: network-preview/
- 기기 관리: devicecare-preview/
- 보안센터: security-preview/
- 업데이트 센터: update-preview/
- 테마 센터: theme-preview/
- 위젯 센터: widget-preview/
- 잠금 화면 디자인: lockscreen-preview/
- 데스크톱 모드 디자인: desktop-preview/

## 아직 실제 시스템 통합이 필요한 기능
- 실제 잠금 화면과 시스템 알림/빠른 설정 대체
- 실제 홈 화면 위젯 공급자와 홈 화면 배치·크기 조절
- 테마를 OS 전체에 적용하는 엔진
- 시스템 수준 창 모드, 분할 화면 및 데스크톱 모드
- 실제 OTA 업데이트, 서명 검증, A/B 또는 복구 기반 설치
- 전체 앱 데이터 백업 및 복원
- 실시간 보안 검사 및 OS 권한 정책
- 하드웨어별 Wi-Fi/Bluetooth/카메라/센서/오디오/가속 등 드라이버 통합
- 오피스 문서 편집 및 포맷별 호환성
- Play 스토어·Google 서비스는 별도 인증·라이선스·호환성 문제 해결 필요

## 안전 및 호환성
대상 기기는 Samsung Galaxy Tab 4 Advanced SM-T536, Android 6.0.1 기반입니다. 프로젝트의 앱 미리보기는 Android API 23 이상으로 빌드합니다. 최신 Android SDK로 컴파일했다는 사실이 최신 Android OS를 실행한다는 뜻은 아닙니다.

현재 기기 Download Mode 기록에 FRP LOCK ON 및 SECURE DOWNLOAD ENABLED가 확인되어 있습니다. 부트로더·서명·복구·파티션 호환성을 검증하기 전에는 테스트 boot image나 ROM을 플래시하지 않습니다. FRP 우회는 시도하지 않습니다.

## 빌드 상태 기록
GitHub Actions에서 각 앱의 APK 빌드와 아티팩트 업로드를 확인한 경우에만 성공으로 기록합니다. 앱별 빌드 결과는 Actions 실행 기록을 기준으로 확인합니다.
