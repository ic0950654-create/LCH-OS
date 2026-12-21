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

## 다음 제작 후보 (아직 미구현)
기존 미리보기 앱과 기능이 겹치지 않도록 아래 항목을 별도 후보로 관리합니다. 이 목록에 있다는 것은 아직 APK나 시스템 기능이 만들어졌다는 뜻이 아닙니다.

### 추가 앱 후보
- 다운로드 관리자: download-manager-preview/ — 목록·상태 UI 미리보기 (실제 다운로드 엔진은 별도 구현 필요)
- 문서 뷰어: document-viewer-preview/ — TXT 읽기 및 PDF 외부 앱 전달 미리보기 (Office/PDF 내장 렌더링은 미구현)
- 연락처: contacts-preview/ — 주소록 읽기·새 연락처 추가 연결 미리보기 (권한 승인 필요)
- 검색 앱: search-preview/ — 설치 앱 및 주요 설정 검색 미리보기 (파일 내용 검색은 미구현)
- 설치 관리자: apk-installer-preview/ — Android 공식 APK 설치 화면 연결 미리보기 (보안 정책 우회 없음)
- 개인정보 센터: privacy-preview/ — LCH 앱 자체 권한 상태 안내 미리보기 (기기 전체 권한 대시보드는 아님)
- 시스템 진단: diagnostics-preview/ — 기기 모델·Android·RAM·저장공간·배터리 정보 미리보기
- 공통 디자인 시스템: design-system/ — 공통 색상·간격·버튼·텍스트 스타일 AAR 라이브러리 (기존 앱 전체 적용은 미완료)

### 추가 시스템 구성 후보
- 알림 센터와 빠른 설정의 실제 Android 6.0.1 SystemUI 통합
- 앱 권한·개인정보 대시보드
- 공통 디자인 시스템(색상, 글꼴, 아이콘, 간격, 라이트/다크 테마)
- 기본 앱 연결 및 파일 형식 열기 규칙
- 업데이트 패키지 서명 검증·복구 절차
- 시스템 로그·진단 정보 화면

### 제작 순서 제안
1. 다운로드 관리자와 문서 뷰어의 독립 미리보기
2. 검색 앱과 연락처의 독립 미리보기
3. 공통 디자인 시스템을 기존 미리보기 앱에 적용
4. Android 6.0.1 프레임워크 기반이 준비된 뒤 시스템 기능 통합 및 기기 검증

설치·실행·하드웨어 제어가 확인되지 않은 기능은 미리보기 화면에만 표시하고 실제 작동한다고 안내하지 않습니다.

