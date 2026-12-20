# SM-T536 test boot image validation

Date: 2026-12-20

## Target

- Device: Samsung Galaxy Tab 4 Advanced Wi-Fi
- Model: SM-T536
- Codename: matisse10wifikx
- Stock base: Android 6.0.1, build T536KXU1APF4
- Kernel source: `moooonje/matisse10wifikx_kernel`
- Kernel source commit: `0b788fd1dbe22efd0e6b72cceae503dae53cc92b`
- Defconfig: `matisse10wifi_00_defconfig`
- Toolchain: Android GCC 4.9 (android-7.1.2_r38)

## Successful build

GitHub Actions run: `50636703145`  
LCH OS commit: `2a5ebb2dae8ea49afd9c981253b833abfa29d970`  
Artifact ID: `17370786546` (expires 2026-12-27)

Generated files:

- `Image`: 14,169,392 bytes
- `Image.gz`: 5,972,960 bytes
- `t536-dt.img`: 460,800 bytes
- `t536-test-boot.img`: 17,278,976 bytes
- `ansi_cprng.ko`: 225,896 bytes
- `cnss_sdio.ko`: 308,008 bytes

## Validation results

All GitHub Actions build and packaging steps completed successfully.

- Kernel image built for ARM64; gzip integrity passed.
- Decompressing `Image.gz` produces the exact `Image` bytes.
- Four T536 board DTBs were built.
- The generated Exynos DTBH image is byte-for-byte identical to the stock DTBH image (SHA-256: `d0b61f983f70d2cb0cb76f6fc3e170949a9ccfebe468e16f5dc33fc48468e2ef`).
- The original stock ramdisk was retained.
- The legacy Android boot image header matches the stock layout: page size 2048, board `SRPOL30A000KU`, kernel address `0x10008000`, ramdisk address `0x11000000`, tags address `0x10000100`.
- Automated byte-for-byte checks confirmed that the new boot image contains the intended kernel, original ramdisk, and DTBH payload at the expected offsets.
- Two ARM64 kernel modules were generated and included in the build artifact.

Test boot image SHA-256:

`ee4d395efeef5e3a479ec3be35a931dd04242c5b1ea19ea380a181dc1f2c7429`

## Important status

This is a **test-only boot image**. It has passed static build and packaging checks, but it has **not** been boot-tested on physical hardware and must **not** be flashed yet.

Before any device test, verify the exact device's Download Mode security/lock status, establish a complete stock-firmware recovery path, and prepare a backup. Do not use recovery images for other Tab 4 variants. A custom binary can affect Knox warranty status, and bootloader unlocking may erase user data.
## Installed firmware check (2026-12-20)

The target tablet reports build fingerprint version `MMB29K.T536KXU1AVG5` in Settings. Samsung's Korean update history identifies `T536KXU1AVG5` as the SM-T536 Android 6.0.1 release (KOO), released 2022-07-18. The existing test artifact above was assembled using stock resources from `T536KXU1APF4`, not AVG5.

A separate public SM-T536 device-tree project also sets its build fingerprint to `T536KXU1AVG5`; its README instructs maintainers to extract proprietary files from matching stock firmware. This is useful evidence for the target build identity, but it does not prove that the APF4 boot resources or test image are interchangeable with AVG5.

**Compatibility gate:** Do not flash the APF4-based `t536-test-boot.img` to the user's AVG5 tablet. Before making a device-specific boot image, obtain and inspect the exact KOO `T536KXU1AVG5` stock package (especially its boot image, ramdisk, DTBH table, and kernel), compare its partition/header details with the existing APF4 reference, and establish a verified stock restore path. The current device's FRP lock is ON; do not attempt bootloader unlocking or factory reset as part of this check.

## Exact AVG5 stock boot resources extracted (2026-12-20)

The automated GitHub Actions firmware-inspection run completed successfully:
- Run: `50650988593`
- Artifact: `sm-t536-avg5-boot-inspection-compact` (17,861,086 bytes)
- Exact firmware: SM-T536 KOO `T536KXU1AVG5`
- AP archive MD5 verification completed successfully before extraction.

Extracted stock boot image details:
- `boot.img`: 17,348,896 bytes; SHA-256 `d17a831a05aa05717e16fcffab1921e367f6b002a1f35a5a7a6904a967c29762`
- Stock kernel payload: 14,176,944 bytes
- Stock ramdisk payload: 2,706,141 bytes; gzip format
- Stock DTBH payload: 460,800 bytes
- Page size: 2048
- Board: `SRPOL30A000KU`
- Kernel address: `0x10008000`
- Ramdisk address: `0x11000000`
- Tags address: `0x10000100`
- DTBH magic/version/entries: `DTBH`, version 2, four entries.

The compact artifact contains the exact AVG5 `boot.img`, extracted kernel, ramdisk, DTBH table, header JSON, and checksums. This replaces the earlier statement that the AVG5 AP archive had not yet been downloaded or inspected.

## Latest packaging attempt and correction

The kernel image and four T536 device-tree blobs compiled successfully in run `50650886171`, but repacking stopped because the workflow referenced `stock/boot/ramdisk.packed` even though the extraction step had written `stock/ramdisk.packed`. The verification step also referenced an old directory layout for the DTBH payload.

The workflow was corrected in commit `8019c1035e3f11a9e73808122efc663a9ec22973`:
- Extract the stock ramdisk and DTBH directly from the exact AVG5 boot image.
- Use consistent `stock/ramdisk.packed` and `stock/dt.img` paths.
- Compare the newly built DTBH image byte-for-byte with the exact AVG5 DTBH payload.
- Verify the stock boot resources from the paths actually produced by extraction.

A new GitHub Actions run (run number 14) was queued after this correction. Its result must be checked before claiming that the test boot image was successfully repacked.

## Safety status

Any generated boot image remains test-only. It has not been boot-tested on physical hardware and must not be flashed. The current tablet's FRP lock is ON. Do not attempt bootloader unlocking, FRP bypass, factory reset, or device flashing as part of this offline build/inspection work. A complete stock restore path and a safe hardware test plan are still required.
