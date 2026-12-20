# LCH OS 부팅 애니메이션

- 원본 디자인: `boot-animation/boot-logo.svg`
- 출력 규격: 1280 x 800, 30 fps
- 색상: 하늘색 → 연보라 → 연한 핑크 그라데이션
- 중앙 로고: 흰색 LCH OS
- 움직임: 짧은 페이드 인, 정지 구간, 페이드 아웃
- 빌드 스크립트: `boot-animation/build-bootanimation.sh`
- GitHub Actions: `.github/workflows/lch-bootanimation-build.yml`
- 출력 아티팩트: `lch-bootanimation-sm-t536-preview`

이 ZIP은 Android bootanimation 형식의 테스트 산출물입니다. 실제 SM-T536의 부팅 파티션/펌웨어와 교체 가능 여부는 별도 검증이 필요합니다. 이 파일을 임의로 플래시하거나 시스템 파티션에 복사하지 마세요.
