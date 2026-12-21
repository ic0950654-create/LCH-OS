# LCH OS 실제 ROM 포팅 계획 (SM-T536)

작성일: 2026-12-21

## 최종 목표
Samsung Galaxy Tab 4 Advanced (SM-T536, 코드명 matisse10wifikx)의 기존 Android 시스템을 대체할 수 있는 LCH OS 시스템 이미지를 만드는 것이다. 개별 APK 모음은 최종 OS가 아니며, 이 문서는 실제 ROM 포팅의 작업 순서와 안전 기준을 정의한다.

## 현재 확인된 기기 기준
- 모델: SM-T536 / Korea KOO
- 기본 펌웨어: T536KXU1AVG5 (Android 6.0.1)
- 커널 계열: Linux 3.18, ARM64
- 메모리: 2GB
- 과거 Download Mode 확인값: FRP LOCK ON, SECURE DOWNLOAD ENABLED, CURRENT BINARY SAMSUNG OFFICIAL, SYSTEM STATUS OFFICIAL, WARRANTY VOID 0
- 기존 커널 빌드 산출물은 정적 빌드 결과일 뿐, 실기기 부팅 검증을 통과한 것이 아니다.

## 단계별 개발 순서

### 0단계 — 기기 자료 및 부팅 이미지 기초 조사 (일부 완료)
이미 수행된 작업:
1. SM-T536 / KOO 및 정품 펌웨어 T536KXU1AVG5 확인.
2. 정품 boot.img 추출, 원본 ramdisk 및 DTBH 검사.
3. 커널과 기기 트리 빌드 성공 기록 확인.
4. boot 이미지 재구성 과정의 ramdisk 경로 문제 수정 커밋 기록 확인.

아직 별도 검증이 필요한 항목:
1. 파티션 표, fstab, init, 암호화/SELinux 구성과 실제 설치 대상 크기 확인.
2. 원본 펌웨어 및 복구 이미지의 완전한 복원 절차 확인.
3. 현재 부트로더의 서명 정책, 잠금 상태, 대체 부팅 항목 지원 여부 확인.
4. 수정된 boot 이미지의 최신 빌드 결과와 정적 검사 확인.
5. 위 항목이 확인되기 전에는 어떤 이미지도 태블릿에 기록하지 않는다.

### 1단계 — 오픈소스 기반 선택 및 소스 정리
1. SM-T536의 SoC 및 보드와 맞는 AOSP/LineageOS 계열 기반을 조사한다.
2. Android 버전은 최신이라는 이유만으로 선택하지 않고, 커널 3.18, vendor blobs, HAL 및 보안 패치의 현실적 호환성을 기준으로 결정한다.
3. device tree, kernel tree, vendor tree, proprietary blobs의 출처와 라이선스를 기록한다.
4. 지원되지 않는 하드웨어 기능은 작동한다고 표시하지 않는다.

### 2단계 — 기기별 하드웨어 지원
- 디스플레이/터치, GPU, 오디오, 카메라, Wi-Fi/블루투스, 센서, 배터리/충전, USB, 저장장치, suspend/resume을 개별 검증한다.
- 기존 커널 소스 및 빌드 결과는 참고 자료로만 사용하며, 부팅 성공이나 하드웨어 동작을 보장하는 것으로 간주하지 않는다.
- Android 6.0.1 vendor 구성과 더 높은 Android 버전의 ABI/HAL 호환성을 별도 확인한다.

### 3단계 — 시스템 통합
- Android framework 및 system image 구성
- LCH 기본 런처, 설정, System UI, 파일/미디어 앱 통합
- 기본 한국어/지역 설정, 파스텔 테마, 부팅 애니메이션 적용
- 서명 키와 빌드 재현성 관리
- 업데이트 패키지의 서명/대상 모델/해시 검증 설계

### 4단계 — 안전한 검증
1. 우선 호스트 빌드 및 정적 검사 수행
2. 가능한 경우 에뮬레이터/가상 환경에서 시스템 구성 검사
3. 부팅 이미지 및 파티션 크기/주소/서명 요건 검사
4. 복구 경로와 원본 펌웨어 복원 가능성을 독립적으로 확인
5. 실기기 시험은 모든 선행 조건이 확인되고 보호자와 함께 준비된 뒤 별도 검토한다.

## 절대 안전 기준
- FRP 우회, 보안 잠금 우회, 임의의 Odin/fastboot 플래시 지시를 하지 않는다.
- 현재 확인된 FRP LOCK ON 및 SECURE DOWNLOAD ENABLED 상태에서 서명/부트로더 호환성을 확인하지 않은 boot.img, recovery.img, ROM을 설치하지 않는다.
- 사용자가 이미 설치한 LCH Launcher/Settings APK는 앱 미리보기이며 ROM이 아니다. 이 앱 설치가 기존 Android를 대체하지 않는다.
- 빌드 성공, 아티팩트 생성, 에뮬레이터 실행, 실기기 부팅 성공은 서로 다른 검증 단계다.
- 데이터 삭제 위험이 있는 작업은 사전 백업/복구 가능성/보호자 확인 없이 진행하지 않는다.

## 현재 상태
- 기기 모델/정품 펌웨어, 원본 boot.img·ramdisk·DTBH 추출/검사, 커널 및 기기 트리 빌드 이력은 확보되어 있다.
- 저장소의 현재 확인 가능한 구성은 Android 앱 미리보기 프로젝트와 문서, 일부 커널/부팅 작업 이력이다. 완성된 AOSP/LineageOS 기반 트리, SM-T536 device/vendor 통합, ROM 시스템 이미지, 복구 가능한 설치 ZIP은 아직 확인되지 않았다.
- 설치 가능한 LCH OS ROM은 아직 없으며, SM-T536 실기기 부팅 검증도 완료되지 않았다.
- 다음 단계는 Android 기반 소스 트리와 device/vendor 구성 확보 및 라이선스/호환성 검토다. 동시에 부트로더·파티션·복구 경로 검증을 완료해야 한다.
- 멀티부팅 메뉴는 기기 부트 체인 지원이 확인되기 전까지 요구사항/설계 상태다.
