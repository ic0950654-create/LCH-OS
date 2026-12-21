# LCH OS 앱 카탈로그 및 현재 구현 상태

이 문서는 미리보기 앱과 실제 시스템 기능을 구분하기 위한 목록입니다. APK 빌드 성공은 SM-T536에서의 설치·실행 또는 ROM 통합을 뜻하지 않습니다.

## 미리보기 앱 프로젝트
- 홈: launcher/ — 홈 화면 디자인 프로토타입; 공통 디자인 시스템 연결 완료, APK 빌드 성공(통합 적용 검증 중)
- 시스템 UI: systemui-preview/ — 빠른 설정·샘플 알림 미리보기
- 설정: settings-preview/ — 설정 분류 화면
- 확장 설정: system-tools-preview/ — 연결, 디스플레이, 소리, 접근성, 개인정보, 앱, 저장공간, 날짜/시간, 언어/입력, 기기 정보의 Android 설정 진입점
- 파일 관리자: filemanager-preview/ — 파일 유형별 선택, 외부 앱으로 열기
- 갤러리: gallery-preview/
- 음악: music-preview/
- 동영상: video-player-preview/
- 메모: memo-preview/ — 자동 저장, TXT 가져오기/내보내기
- 계산기: calculator-preview/
- 시계: clock-preview/
- 달력: calendar-preview/ — 월 이동, 날짜 선택, 날짜별 일정 메모 저장/삭제
- 녹음기: recorder-preview/ — 마이크 권한, AAC 녹음, 파일 목록·재생·삭제
- 브라우저: browser-preview/ — 즐겨찾기·최근 방문 기록, 검색어 검색, JavaScript/로컬 파일 접근 제한
- 앱 센터: appcenter-preview/ — 설치된 LCH 앱 자동 검색 및 실행
- AI 도우미: ai-preview/ — 오프라인 앱 실행/설정 명령; 생성형 AI 연결은 미구현
- 백업/복원: backup-preview/ — 선택 파일 ZIP 백업/복원; 앱 데이터/시스템 전체 백업은 미지원
- 네트워크: network-preview/ — 연결 상태 조회 및 Android Wi-Fi/무선/VPN 설정 열기
- 기기 관리: devicecare-preview/ — 배터리 상태/온도/전압, RAM, 저장공간 표시 및 Android 설정 바로가기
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

## 추가 미리보기 앱 및 빌드 상태
- 다운로드 관리자: download-manager-preview/ — Android DownloadManager 연결 코드 추가; 최신 빌드/기기 다운로드 검증 대기
- 문서 뷰어: document-viewer-preview/ — APK 빌드 성공 (TXT 표시, PDF 외부 앱 전달; Office/PDF 내장 렌더링 미구현)
- 연락처: contacts-preview/ — APK 빌드 성공 (주소록 권한 승인 필요)
- 검색 앱: search-preview/ — APK 빌드 성공 (설치 앱 및 주요 설정 검색; 파일 내용 검색 미구현)
- 설치 관리자: apk-installer-preview/ — APK 빌드 성공 (Android 공식 설치 화면 연결, 보안 정책 우회 없음)
- 개인정보 센터: privacy-preview/ — APK 빌드 성공 (LCH 앱 자체 권한 상태 안내; 기기 전체 권한 대시보드는 아님)
- 시스템 진단: diagnostics-preview/ — APK 빌드 성공 (기기 모델·Android·RAM·저장공간·배터리 정보)
- 공통 디자인 시스템: design-system/ — AAR 빌드 성공(실행 50739047397); 홈 통합 빌드 성공(실행 50739197809); 설정 및 전체 30개 미리보기 앱에 공통 라이브러리 의존성 연결 작업 반영. 전체 30개 앱 통합 APK 빌드 실행 50740084808 대기 중. 라이브러리 연결은 UI 전체 교체/실제 OS 기능 구현 완료를 뜻하지 않음.

## 추가 시스템 구성 후보
- Android 6.0.1 SystemUI 실제 통합 — 설계 문서: docs/ANDROID6_SYSTEMUI_INTEGRATION.md
- 앱 권한·개인정보의 시스템 전체 대시보드
- 공통 디자인 시스템을 나머지 미리보기 앱에도 순차 적용
- 기본 앱 연결 및 파일 형식 열기 규칙
- 업데이트 패키지 서명 검증·복구 절차
- 시스템 로그·진단의 안전한 내보내기
- 실제 OTA, 창 모드/분할 화면, OS 수준 테마 엔진
- 하드웨어별 Wi-Fi/Bluetooth/카메라/센서/오디오/가속 드라이버 통합

## 다음 개발 순서
1. 공통 디자인 시스템 AAR 빌드 성공 확인 후 기존 앱에 실제 연결
2. 파일 형식 열기 및 공유 흐름의 호환성 테스트
3. Android 6.0.1 SystemUI 소스·삼성 변경사항 비교
4. 업데이트 서명 검증과 stock 복구 절차 설계 및 테스트
5. 정확한 기기 소스/벤더 구성요소를 확보한 뒤 ROM 통합 가능성 평가

설치·실행·하드웨어 제어가 확인되지 않은 기능은 미리보기 화면에만 표시하고 실제 작동한다고 안내하지 않는다.

## 최근 기능 보강 (2026-12-21)
- LCH 파일: 파일 형식별 SAF 선택 및 선택 파일 외부 앱 열기.
- LCH 메모: 자동 저장과 TXT 가져오기/내보내기.
- LCH Mail: 로컬 임시저장만 추가. 서버·도메인·OTP 설정은 보류.
- LCH 브라우저: 즐겨찾기와 방문 기록, 안전한 URL 제한.
- LCH 앱센터: 설치된 LCH 앱 검색/실행.
- LCH 백업: 사용자가 직접 고른 파일의 ZIP 백업/복원.
- LCH 도우미: 오프라인 앱 실행 및 시스템 설정 명령.
- LCH 다운로드: Android DownloadManager 기반 다운로드 관리.
- LCH 네트워크/기기 관리: 실제 연결/배터리/저장공간/RAM 상태 조회 및 Android 설정 진입점.
- 위 기능은 소스 반영 상태이며, Actions 빌드 및 SM-T536 실기기 검증은 별도 확인이 필요합니다.

- 시스템 UI: systemui-preview/ — 실시간 시계/날짜, Wi-Fi·블루투스·비행기 모드·배터리 상태 표시, Android 설정 바로가기, 사용자가 허용한 경우 활성 알림 최대 30개 미리보기. 실제 SystemUI 교체 아님.

- LCH 데스크톱: desktop-preview/ — 파일·메모·설정 카드와 하단 Dock 버튼을 설치된 미리보기 앱 실행에 연결. 실제 데스크톱 모드/자유 창 시스템은 아님.
- LCH 잠금화면: lockscreen-preview/ — 실시간 시계/날짜와 배터리 수신기 생명주기 보강, 실제 알림이 아닌 안내 문구 표시. Android 시스템 잠금화면을 대체하지 않음.

- LCH 설정: settings-preview/ — '알림 및 빠른 설정' 설정 항목 및 설정 검색 결과에서 LCH System UI 미리보기 실행 연결.
