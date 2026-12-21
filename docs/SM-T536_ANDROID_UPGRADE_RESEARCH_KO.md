# SM-T536 Android 업그레이드 조사

조사 기준일: 2026-12-21

## 대상 기기
- 모델: Samsung Galaxy Tab 4 Advanced SM-T536
- 코드명: `matisse10wifikx`
- SoC: Exynos 7870
- 현재 확인된 펌웨어: `T536KXU1AVG5`
- 현재 Android: 6.0.1 (API 23)
- 지역 CSC: KOO (대한민국)

## 공식 Android 업데이트
삼성 공식 업데이트 이력에서 SM-T536의 최신 확인 빌드는 `T536KXU1AVG5`, Android 6.0.1, 릴리즈 날짜 2022-07-18이다. 이전 빌드도 모두 Android 6.0.1이다.
공식 이력: https://doc.samsungmobile.com/SM-T536/000191170327/kor.html

따라서 공식 OTA/순정 펌웨어만으로 Android 7 이상으로 올릴 수 있다는 근거는 현재 확인되지 않았다.

## 커스텀 ROM 조사 결과
- 정확한 모델 코드 `matisse10wifikx`를 대상으로 한 완성·검증된 LineageOS 또는 Android 7+ 설치 패키지는 이번 조사에서 확인하지 못했다.
- Galaxy Tab 4의 `matissewifi` 계열 ROM 자료가 존재하지만, SM-T536과 동일 모델이라고 볼 수 없다.
- 다른 Galaxy Tab 모델이나 유사한 Exynos 7870 기기용 ROM은 보드, 장치 트리, 커널, 디스플레이, 터치, Wi-Fi/블루투스, 파티션 구성이 다를 수 있으므로 SM-T536에 직접 설치하면 안 된다.
- postmarketOS용 `matisse10wifikx` 장치 패키지 저장소는 확인했지만, 이것은 Android ROM이나 설치 가능한 Android 업데이트가 아니다: https://github.com/Roynas-Android-Playground/pmaports-matisse10wifikx

## 안전한 다음 작업
1. SM-T536의 현재 부트로더/복구 환경과 파티션 정보를 이미 확보한 자료에서 재검토한다.
2. APF4와 AVG5의 stock boot/recovery/DTB 및 vendor 파일 차이를 비교한다.
3. 정확한 SM-T536용 Android device tree/vendor/kernel 기반이 확보되는지 검증한다.
4. 빌드 가능한 근거와 부팅·하드웨어 검증 계획이 생기기 전에는 설치 이미지나 플래시 지침을 만들지 않는다.

## 설치 금지 주의
- SM-T530/T535/T580/T395 등 다른 모델용 ROM을 SM-T536에 설치하지 않는다.
- Odin용 공식 펌웨어와 TWRP용 커스텀 ROM ZIP은 서로 다른 형식이다.
- 현재 확인된 프로젝트 산출물(커널 테스트 이미지 포함)은 SM-T536 실기기 부팅이 검증되지 않았다. 시험 boot.img, recovery.img 또는 ROM을 태블릿에 플래시하지 않는다.
- 실제 설치 전에는 데이터 백업, 모델/부트로더 호환성, 복구 가능성을 별도로 확인해야 한다.

## 현재 결론
SM-T536의 공식 Android 최신 버전은 Android 6.0.1이다. Android 7 이상으로의 업그레이드는 현재 공식 지원 경로가 확인되지 않았고, 정확한 SM-T536용 검증된 커스텀 ROM도 확인되지 않았다. 따라서 다음 단계는 무리한 플래시가 아니라 정확한 모델 기반 포팅 가능성 조사다.
