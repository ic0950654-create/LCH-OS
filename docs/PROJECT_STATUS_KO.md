# LCH OS 진행 현황 및 남은 작업

마지막 정리: 2026-12-21

## 현재 범위
현재 저장소의 결과물은 Android 6.0.1(API 23) 호환을 목표로 하는 개별 앱 미리보기 프로젝트다. 아직 SM-T536에 설치할 수 있는 완성 ROM, 시스템 이미지 또는 단일 설치 프로그램은 없다.

## 미리보기 앱 카탈로그
다음 앱은 저장소에 별도 프로젝트로 존재한다. 앱 폴더가 있다는 사실과 최신 소스의 빌드 성공은 구분하며, 각 앱의 실제 기기 동작은 별도 확인이 필요하다.

- 기본 화면: launcher, lockscreen-preview, systemui-preview, desktop-preview
- 개인화: theme-preview, widget-preview
- 시스템/설정: settings-preview, system-tools-preview, devicecare-preview, network-preview
- 파일/미디어: filemanager-preview, gallery-preview, music-preview, video-player-preview, document-viewer-preview, download-manager-preview
- 생산성: memo-preview, calculator-preview, calendar-preview, clock-preview, recorder-preview, contacts-preview
- 인터넷/검색: browser-preview, search-preview, lch-mail-preview
- 관리/보안: appcenter-preview, apk-installer-preview, backup-preview, security-preview, privacy-preview, diagnostics-preview, update-preview
- 기타: ai-preview

## 최근 UI 변경
- 잠금화면 미리보기: 실시간 시계/날짜, 샘플 알림, 배터리 잔량 표시 시도, 날씨·일정 카드, 알림 센터 및 홈 앱 연결.
- 홈 미리보기: 위젯 편집 센터 바로가기, 초 단위 시계/날짜 갱신, 실제 배터리 잔량 표시.
- 홈 위젯 연결: 위젯 센터의 '홈 화면에 적용' 버튼이 크기와 위젯 표시 선택을 LCH 홈 미리보기에 전달. 홈에서 날씨/일정/메모/음악 카드 표시 여부와 크기 반영. 날씨·일정·음악 데이터는 예시 화면이며 OS AppWidget 호스트가 아닌 LCH 런처 내부 카드.
- 설정/테마: 설정 검색, 테마 선택 상태 및 기본 테마 초기화.
- 업데이트 센터: manifest schemaVersion/channel 검증, 기기 모델 대상 필터 추가. 설치/다운로드/롤백은 여전히 미지원.
- 설정 미리보기: Wi-Fi, 테마, 배터리 등 설정 이름을 입력해 결과를 선택하는 검색 대화상자.
- 테마 센터: 선택한 테마 이름 표시 및 기본 테마 초기화 버튼.
- 런처의 주요 앱 실행 패키지 이름을 앱별 Gradle applicationId와 대조했으며, 검사한 앱들은 일치함.
- 위젯 센터: 크기 프리셋(작게/보통/크게), 위젯 표시 상태 전환, 기본 배치 초기화. 설정은 위젯 센터 앱의 SharedPreferences에 저장되며, 현재 실제 홈 런처의 위젯 위치/크기를 바꾸지는 않는다.
- LCH 메모: 자동 저장 및 TXT 파일 가져오기/내보내기.
- LCH 다운로드: Android DownloadManager 연결, 진행률 조회, 다운로드 취소, 완료 파일 열기. HTTP/HTTPS URL만 허용하며 INTERNET 권한 추가.
- LCH 앱센터: 설치된 com.lch.os.* 앱 자동 검색 및 실행.
- LCH 백업/복원: 사용자가 선택한 파일 여러 개를 ZIP으로 내보내고 ZIP을 선택한 폴더에 복원. 최대 압축 해제 총량 100MB, 500개 파일 제한. 다른 앱의 비공개 데이터/시스템 전체 백업은 아님.
- LCH 브라우저: 즐겨찾기, 최근 방문 기록(최대 30개), 기록 삭제, 검색어 검색, HTTP/HTTPS만 허용, JavaScript 및 로컬 파일 접근 비활성화.
- LCH 파일: 파일 종류별 선택(image/audio/pdf/video/all), 선택 파일 이름 표시 및 외부 앱으로 열기.
- LCH 기기 관리: 배터리 잔량/건강/온도/전압, 저장공간, RAM 정보와 Android 설정 바로가기.
- LCH 네트워크: 연결 상태 조회와 Wi-Fi/무선/VPN Android 설정 바로가기.
- LCH 달력: 월 이동, 날짜 선택, 날짜별 일정 메모 저장/삭제.
- LCH 녹음기: 마이크 권한 요청, AAC 녹음, 녹음 파일 목록·재생·삭제.
- LCH 도우미: 메모·계산기·시계·달력·파일·갤러리·음악·브라우저 실행, Wi-Fi/블루투스/배터리 설정 열기, 시간/날짜 표시. 실제 생성형 AI 연결은 아님.
- LCH Mail: 메일 임시저장을 기기에 저장. 실제 이메일 서버/도메인 설정은 사용자 요청에 따라 추후로 보류.
- 각 변경은 GitHub Actions에서 빌드 검증이 필요하며, queued/in_progress 상태는 성공으로 간주하지 않는다. 현재 최신 관련 실행은 queued 상태이며 성공으로 확인되지 않음.
- System Extras run 50746406248은 잠금화면/데스크톱/시스템 도구 3개 APK 빌드 및 업로드 성공.

## 아직 남은 개발
1. 앱별 최신 빌드 결과 확인 및 실패 수정.
2. 최근 수정된 메모/다운로드/백업/앱센터/브라우저/파일/달력/녹음기/네트워크/기기관리 앱의 Actions 빌드 성공 및 Android 6 실기기 테스트.
3. 런처의 앱 패키지 연결을 각 앱의 실제 applicationId와 대조해 잘못된 링크 수정.
4. Android 6.0.1 권한·파일 공유·기본 앱 연결·백그라운드 제한 테스트.
5. SystemUI는 AOSP 기반 시스템 구성요소로 별도 포팅해야 한다. 현재 SystemUI APK 미리보기는 실제 상태바/알림 패널을 대체하지 않는다.
6. 업데이트 서버는 manifest 조회 단계다. 안전한 업데이트에는 서명 검증, 대상 기기/빌드 확인, 무결성 확인, 복구/롤백 절차가 더 필요하다.
7. 백업·복원은 사용자 선택 파일 ZIP 기능을 추가했지만, 대용량/손상 ZIP·기기별 SAF 호환 테스트가 필요하며 앱 데이터/시스템 전체 백업은 미지원.
8. 날씨, 실제 이메일 송수신, 생성형 AI, 신고 서버 등 외부 서비스는 실제 서버/계정 설정과 테스트가 필요하다. 사용자가 이메일 설정은 나중에 하기로 했으므로 지금은 서버·도메인·결제 설정을 진행하지 않는다.
9. SM-T536용 ROM 작업은 정확한 소스/벤더 파일/파티션/서명/복구 경로 확인 후 별도 단계에서 진행한다.

## 안전한 완료 기준
- 소스 작성: 코드가 저장소에 있음.
- 빌드 성공: 해당 GitHub Actions run이 completed/success.
- 미리보기 검증: 앱 실행 및 주요 동작 확인.
- 실기기 검증: SM-T536에서 Android 6.0.1로 실제 확인.
- ROM 통합: 시스템 파티션/부팅/복구까지 검증된 별도 단계.

위 상태를 서로 혼동하지 않는다. FRP LOCK ON 및 SECURE DOWNLOAD ENABLED가 확인된 상태이므로 잠금 우회, 임의 플래시, 검증되지 않은 boot.img/ROM 설치는 하지 않는다.

## 시스템 UI 미리보기 보강 (2026-12-21)
- 실제 시각/날짜를 표시하고 Wi-Fi·블루투스·디스플레이·소리·비행기 모드·배터리의 Android 설정 화면으로 이동하도록 보강.
- Android NotificationListenerService를 추가해 사용자가 설정에서 알림 접근을 직접 허용한 경우 활성 알림 최대 30개를 미리보기 앱 안에 표시.
- 알림 접근 권한은 사용자가 Android 설정에서 직접 켜야 하며, 이 앱은 시스템 상태 표시줄/알림창을 대체하거나 알림을 임의로 제어하지 않음.
- 해당 변경의 GitHub Actions 빌드 실행: 50748315973 (queued 확인; 성공 미확인).

- 시스템 UI 추가 보강: Wi-Fi/블루투스/비행기 모드의 켜짐·꺼짐 상태와 배터리 잔량을 읽기 전용으로 표시. 토글은 Android 보안 제한상 설정 화면에서 사용자가 직접 변경.

## 데스크톱·잠금화면 추가 보강 (2026-12-21)
- LCH 데스크톱 미리보기의 파일/메모/설정 창 카드와 하단 홈/파일/브라우저/설정 버튼을 설치된 해당 LCH 앱 실행으로 연결. 미설치 앱은 안내 메시지 표시.
- 잠금화면 미리보기의 시계 갱신을 화면 활성 중에만 실행하도록 정리하고, 배터리 변경 수신기를 화면 생명주기에 맞춰 등록/해제. 배터리 잔량은 실시간 갱신.
- 잠금화면 알림 문구는 실제 알림처럼 보이는 가짜 샘플 대신 LCH 시스템 UI에서 알림을 확인하라는 안내로 변경.
- 변경 소스는 GitHub 반영. 최신 APK 빌드 및 SM-T536 실기기 테스트는 아직 성공 확인 전.

- 설정 앱의 '알림 및 빠른 설정' 항목과 설정 검색 결과를 LCH System UI 미리보기 실행으로 연결. 설정 화면에서 시스템 UI를 바로 열 수 있음.

## 통합 빌드 안정화 설정 (2026-12-21)
- 통합 APK 빌드의 동시 실행 수를 12개에서 4개로 낮춰 빌드 자원 충돌 가능성을 줄임.
- 같은 브랜치의 새 커밋이 기존 통합 빌드를 자동 취소하지 않도록 concurrency 취소 설정을 비활성화.
- Gradle 캐시 설정, APK 산출물 존재 검사, 33개 APK 수량 검사, ZIP 무결성 검사 및 14일 artifact 보존을 추가.
- 변경 커밋: e96606baef4d88f6bb9ca7e4cb8e4af6789043f2. 통합 빌드 실행 50749632001은 pending 상태로 확인되었으며 성공 여부는 아직 확인되지 않음.
