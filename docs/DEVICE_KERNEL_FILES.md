# SM-T536 커널 설정 및 장치 정보 조사

## 새로 확인한 파일

원본 커널 저장소 `moooonje/matisse10wifikx_kernel`에서 다음 파일을 확인했습니다.

1. `arch/arm64/configs/matisse10wifi_00_defconfig`
   - Linux/arm64 3.18.14 설정 파일
   - Exynos 7870 지원 설정(`CONFIG_SOC_EXYNOS7870=y`) 포함
2. `arch/arm64/boot/dts/exynos7870-matisse10wifi_kor_open_00.dts`
   - 모델 설명: Samsung MATISSE10 WIFI KOR rev00, Exynos7870
   - 프로젝트 이름에 T536 표기가 있음
   - 공통 장치 정보 파일과 GPIO·배터리 관련 파일을 불러옴
3. `arch/arm64/boot/dts/exynos7870-matisse10wifi_common.dtsi`
   - 화면 터치 장치 항목에서 최대 좌표 1280×800 및 프로젝트 이름 T536을 확인
   - 저장장치, USB, 버튼, 센서 등 장치 정보가 포함됨

## 중요한 주의 사항

장치 정보 파일이 존재한다고 해서 현재 커널이 바로 빌드되거나 태블릿에서 부팅된다는 뜻은 아닙니다.

특히 확인한 `arch/arm64/boot/dts/Makefile`의 DTB 목록에는 위 T536 전용 DTS 이름이 직접 등록되어 있지 않습니다. 이 파일이 실제 제작 과정에서 어떤 방식으로 선택되는지 추가 확인이 필요합니다.

또한 DTS가 불러오는 GPIO 및 배터리 파일, 컴파일러 버전, 커널 설정과 부팅 이미지 포장 방법도 확인해야 합니다.

## 다음 확인 항목
- DTS가 불러오는 파일이 모두 존재하는지
- T536용 DTB를 빌드하는 원래 명령 또는 설정
- defconfig의 DTB 이미지 관련 설정
- 원본 펌웨어와 부팅 이미지 형식의 일치 여부

## 안전
현재는 소스와 설정 파일을 찾은 단계입니다. 빌드 성공이나 실제 기기 부팅은 아직 검증되지 않았습니다. 검증 전에는 태블릿에 플래시하지 않습니다.

## 원본 자료
- 커널 소스: https://github.com/moooonje/matisse10wifikx_kernel
- 설정 파일: https://github.com/moooonje/matisse10wifikx_kernel/blob/primary/arch/arm64/configs/matisse10wifi_00_defconfig
- T536 장치 정보: https://github.com/moooonje/matisse10wifikx_kernel/blob/primary/arch/arm64/boot/dts/exynos7870-matisse10wifi_kor_open_00.dts
