# SM-T536 Android 업그레이드 조사

조사 기준일: 2026-12-21

## 대상 기기
- 모델: Samsung Galaxy Tab 4 Advanced SM-T536
- 코드명: `matisse10wifikx`
- SoC: Exynos 7870 계열 (기존 펌웨어/기기 조사 기록)
- 현재 확인된 펌웨어: `T536KXU1AVG5`
- 현재 Android: 6.0.1 (API 23)
- 지역 CSC: KOO (대한민국)

## 공식 Android 업데이트
삼성 공식 업데이트 이력에서 SM-T536의 최신 확인 빌드는 `T536KXU1AVG5`, Android 6.0.1이다.
공식 이력: https://doc.samsungmobile.com/SM-T536/000191170327/kor.html

삼성 제품 카탈로그도 SM-T536을 Android 6.0 기반 제품으로 기재한다. 같은 카탈로그에서 SM-T580 등 다른 모델의 Android 버전이 더 높게 표시되지만, 모델별 하드웨어가 다르므로 그 펌웨어를 SM-T536에 사용할 수 있다는 뜻은 아니다.
참고: https://images.samsung.com/is/content/samsung/p5/sec/business/insights/catalog-download/2018/07/GB-20180704-2.pdf

따라서 공식 OTA/순정 펌웨어만으로 Android 7 이상으로 올릴 수 있다는 근거는 현재 확인되지 않았다.

## 커스텀 ROM 조사 결과
- 정확한 모델 코드 `matisse10wifikx`를 대상으로 한 완성·검증된 Android 7+ 설치 패키지는 이번 공개 자료 조사에서 확인하지 못했다.
- /e/OS 커뮤니티의 Galaxy Tab 4 기기 목록에는 `matisse10wifikx` / SM-T536이라는 기기 식별자가 언급되어 있다. 하지만 기기 목록에 이름이 등장하는 것만으로 실제 설치 가능한 빌드가 존재하거나 작동이 검증됐다고 볼 수 없다: https://community.e.foundation/t/unofficial-builds-samsung-galaxy-tab-4-for-e-os-r-millet-and-matisse/53260
- 공개된 Tab 4 Light Project의 `matissewifi` 공통 장치 트리는 SM-T530 계열을, `matisselte` 트리는 SM-T535를 명시한다. SM-T536의 `matisse10wifikx`와 동일 기기가 아니므로 그대로 사용하면 안 된다:
  - https://github.com/matissewifi/android_device_samsung_matisse-common
  - https://github.com/matissewifi/android_vendor_samsung_matisselte
- 별도 검색 결과에서도 SM-T536은 Exynos 계열인 반면 일부 비슷한 이름의 Tab 4 모델은 다른 SoC를 사용한다는 점이 확인된다. 모델명이나 제품 외형이 비슷하다는 이유로 ROM을 교차 설치하면 안 된다.
- postmarketOS용 `matisse10wifikx` 장치 패키지 저장소는 확인했지만, 이것은 Android ROM이나 설치 가능한 Android 업데이트가 아니다: https://github.com/Roynas-Android-Playground/pmaports-matisse10wifikx

## 현재 기술 판단
현재 자료만으로는 SM-T536용 Android 7/8/9/10 이상의 ROM을 안전하게 빌드하거나 설치할 수 있다고 확정할 수 없다. Android 버전을 올리려면 정확한 SM-T536용 device tree, vendor/proprietary blobs, 커널 호환성, HAL, SELinux 정책, 파티션/부트 이미지 구성이 필요하다. 유사 모델용 소스는 참고 자료일 뿐, 호환성 증거가 아니다.

## 안전한 다음 작업
1. 저장소에 보관된 SM-T536 AVG5/APF4 정품 펌웨어의 boot, recovery, DTB, ramdisk 및 vendor 관련 파일 목록을 재검토한다.
2. SM-T536 전용 device tree와 vendor blobs의 공개 출처 및 라이선스 여부를 확인한다.
3. Android base 선택은 실제 커널/HAL 호환성을 기준으로 한다. 단순히 가장 높은 버전을 고르지 않는다.
4. 소스 트리가 확보되면 먼저 호스트 빌드와 정적 검사를 수행한다.
5. 빌드 성공, 에뮬레이터 구동, 실기기 부팅은 각각 별도 검증 단계로 기록한다.
6. 복구 이미지와 원본 펌웨어 복원 가능성이 검증되기 전에는 기기에 어떤 이미지도 기록하지 않는다.

## 설치 금지 주의
- SM-T530/T535/T580/T395 등 다른 모델용 ROM을 SM-T536에 설치하지 않는다.
- Odin용 공식 펌웨어와 TWRP용 커스텀 ROM ZIP은 서로 다른 형식이다.
- 과거 Download Mode에서 확인한 FRP LOCK ON 및 SECURE DOWNLOAD ENABLED 상태를 고려해, 서명/부트로더 호환성을 확인하지 않은 boot.img, recovery.img, ROM을 플래시하지 않는다.
- 현재 확인된 프로젝트 산출물(커널 테스트 이미지 포함)은 SM-T536 실기기 부팅이 검증되지 않았다.
- 실제 설치 전에는 데이터 백업, 모델/부트로더 호환성, 복구 가능성을 별도로 확인해야 한다.

## 현재 결론
SM-T536의 공식 Android 최신 확인 버전은 Android 6.0.1이다. Android 7 이상으로의 공식 업그레이드 경로는 확인되지 않았으며, 공개 자료 조사에서도 SM-T536용으로 완성·검증된 커스텀 Android ROM은 확인하지 못했다. 따라서 다음 작업은 SM-T536 전용 소스와 vendor 구성의 확보 가능성을 조사하는 것이다. 아직 설치 가능한 업그레이드 파일은 없다.


## 비공식 커스텀 ROM 추가 조사 (2026-12-21)
사용자가 요청한 비공식 ROM을 대상으로 XDA, 4PDA, /e/OS 커뮤니티 및 GitHub 공개 자료를 추가 확인했다.

### 확인된 자료와 판정
- 4PDA의 Galaxy Tab 4 10.1 펌웨어 정리 페이지는 Android 7.1.2/9/10/11/13 커스텀 ROM을 소개하지만, 해당 항목은 [T530] 또는 [T531]로 명시되어 있다. SM-T536용 빌드라고 볼 수 없다: https://4pda.to/forum/index.php?showtopic=597536&st=4260
- 같은 4PDA 페이지의 2026-01-11 게시글에서 포럼 관리자는 SM-T536은 한국 내수 Exynos 모델이며 비공식 ROM이 없다고 답했다. 이어진 답변에서도 Snapdragon 기반 글로벌 모델용 LineageOS 18.1과 SM-T536은 하드웨어가 달라 부팅 루프가 날 수 있다고 경고한다.
- /e/OS 커뮤니티의 Tab 4 비공식 빌드 목록은 `matissewifi` (SM-T530), `matisselte` (SM-T535), `matissevewifi` (SM-T533) 빌드를 구분한다. 같은 목록에 SM-T536 / `matisse10wifikx`가 기기 식별표에 등장하더라도 다운로드 가능한 T536용 ROM을 제공하는 것은 아니다: https://community.e.foundation/t/unofficial-builds-samsung-galaxy-tab-4-for-e-os-r-millet-and-matisse/53260?page=2
- 공개 GitHub에서 확인된 정확한 SM-T536 전용 자료는 커널 소스 저장소 `moooonje/matisse10wifikx_kernel` 및 postmarketOS 장치 패키지다. 이것들은 Android ROM ZIP이 아니며 설치용 Android OS 이미지도 아니다: https://github.com/moooonje/matisse10wifikx_kernel ; https://github.com/Roynas-Android-Playground/pmaports-matisse10wifikx
- 검색 결과 중 SM-T536용 CF-Auto-Root는 Android 6.0.1 기기 루팅 자료이지 Android 버전을 올리는 커스텀 ROM이 아니다.

### 결론 업데이트
이번 추가 조사에서도 SM-T536 (`matisse10wifikx`) 전용 Android 7 이상 비공식 ROM ZIP 또는 검증된 설치 빌드는 찾지 못했다. 검색에서 보이는 LineageOS 14.1/16/17.1/18.1/20 및 crDroid 자료는 T530/T531 등 다른 모델용이므로 SM-T536에 설치하면 안 된다.

따라서 현시점의 정직한 답은 **비공식 ROM도 공개적으로 확인 가능한 SM-T536 전용 설치본은 찾지 못했다**는 것이다. 다음 단계는 정확한 SM-T536 커널 소스와 stock firmware를 이용해 전용 device/vendor 구성이 존재하는지 더 깊게 조사하거나, 없으면 직접 포팅을 준비하는 것이다.
