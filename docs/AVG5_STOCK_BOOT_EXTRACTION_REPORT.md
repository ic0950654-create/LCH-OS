# SM-T536 KOO AVG5 원본 boot.img 추출 보고서

## 추출 정보
- 모델: SM-T536
- CSC: KOO
- 펌웨어: T536KXU1AVG5
- AP 다운로드: samloader-rs 3.0.1을 사용한 GitHub Actions 실행에서 성공
- AP 파일 MD5 검증: 해당 실행에서 통과
- AP 내부 boot.img 추출: 성공
- boot.img 크기: 17,348,896 bytes
- boot.img SHA-256: d17a831a05aa05717e16fcffab1921e367f6b002a1f35a5a7a6904a967c29762

## Android boot image 헤더
- Magic: ANDROID!
- Kernel size: 14,176,944 bytes
- Kernel load address: 0x10008000
- Ramdisk size: 2,706,141 bytes
- Ramdisk load address: 0x11000000
- Second stage size: 0
- Tags address: 0x10000100
- Page size: 2048
- DT size: 460,800
- Board string (NUL padding 제거): SRPOL30A000KU
- DT payload magic at calculated offset: DTBH

## 검증 단계에서 발견된 오류
추출과 헤더 파싱은 위 정보를 출력할 때까지 진행되었다. 이후 자동 assert에서 board 문자열 비교가 실패했다. 원인은 Python 코드가 NUL byte를 제거할 때 실제 0x00 byte 대신 역슬래시와 0 문자 두 바이트를 구분자로 사용한 문자열 이스케이프 오류였다. 동일 코드에서 ramdisk magic 검사와 SHA256 파일 줄바꿈에도 이스케이프 오류가 있어 함께 수정했다.

수정 커밋: ffd734e63fe9307850be5c2504908989dbdfb714
수정된 워크플로우는 아직 재실행/통과 확인이 필요하다.

## 주의
- 이 보고서는 원본 boot.img 구조 추출 결과이며 LCH OS 이미지가 아니다.
- 원본 boot.img 및 커널이 실제 태블릿에서 새로 빌드한 이미지와 호환되는지 부팅 테스트는 하지 않았다.
- 아직 플래시/설치하지 않는다.
- 파티션 레이아웃, 서명/부트로더 제한, 복구 절차 검증은 별도 필수 단계다.
