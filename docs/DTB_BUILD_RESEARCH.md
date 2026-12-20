# T536 장치 트리 빌드 가능성 조사

## 확인한 점

원본 커널 저장소 `moooonje/matisse10wifikx_kernel`에서 T536용 보드 파일과 그 파일이 불러오는 추가 파일들을 확인했습니다.

### 확인된 파일
- `exynos7870-matisse10wifi_kor_open_00.dts`: T536 / MATISSE10 WIFI KOR rev00 보드 이름을 명시합니다.
- `exynos7870-matisse10wifi_common.dtsi`: 공통 장치 설정을 담고 있으며, 내부의 터치스크린 항목에는 1280×800 좌표와 `T536` 프로젝트명이 있습니다.
- `exynos7870-matisse10wifi_kor_open_gpio_00.dtsi`: 보드 GPIO 설정 파일입니다.
- `exynos7870-matisse10wifi_kor_open_battery_00.dtsi`: 배터리 및 충전 관련 설정 파일입니다.
- `modem-ss315ap-pdata.dtsi`, `exynos_gpio_config_macros.dtsi`, `exynos7870.dtsi`, `exynos7870-rmem-2000MB.dtsi`: 위 파일들이 참조하는 추가 파일도 저장소에서 확인했습니다.

## 발견한 빌드 장애 가능성

1. `arch/arm64/boot/dts/Makefile`의 Exynos7870 목록에는 공용 보드 DTB만 등록되어 있고, `exynos7870-matisse10wifi_kor_open_00.dtb` 항목은 보이지 않습니다.
2. 따라서 T536용 DTS가 저장소에 있어도 기본 `make dtbs` 과정에서 자동으로 만들어지지 않을 가능성이 있습니다.
3. T536 DTS는 보드별 GPIO·배터리 파일을 추가로 포함하므로, 해당 파일과 드라이버의 호환 여부를 함께 확인해야 합니다.
4. 공통 DTSI 안에는 다른 기기 계열의 주석/모델 문구도 남아 있습니다. T536용으로 실제 맞는 설정인지 검증이 필요합니다.

## 현재 결론

T536를 대상으로 한 장치 트리 소스는 존재하고, 주요 include 파일도 확인했습니다. 하지만 기본 DTB 목록에 등록되어 있지 않아 빌드 연결 작업이 필요할 수 있습니다. 이것은 아직 소스 검토 결과이며, DTB 컴파일이나 실제 부팅 성공을 의미하지 않습니다.

## 다음 단계
- DTS Makefile 등록 방식 및 기존 빌드 스크립트 조사
- T536 DTS가 참조하는 모든 하위 include와 드라이버 확인
- 실제 컴파일 환경에서 DTB만 먼저 빌드해 오류 확인
- DTB 및 커널 빌드 성공 후에도 기기 부팅은 별도의 검증 단계로 진행

## 안전
기기 파티션 변경이나 플래시는 아직 하지 않습니다. 원본 펌웨어 백업과 복구 절차를 먼저 확보해야 합니다.
