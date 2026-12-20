# SM-T536 boot-image research

Status: kernel and one board DTB have compiled successfully; no image has been flashed or boot-tested.

## Target identity
- Device: Samsung Galaxy Tab 4 Advanced Wi-Fi, SM-T536
- Device tree name: `matisse10wifikx`
- Kernel source: `moooonje/matisse10wifikx_kernel`
- Kernel source Makefile reports Linux `3.18.14`
- Stock firmware dump: `Exynos7870-labs/samsung_matisse10wifikx_dump`
- Stock dump branch: `matisse10wifikx-user-6.0.1-MMB29K-T536KXU1APF4-release-keys`

## Stock boot metadata
Read from `boot/img_info` in the stock dump:
- page size: 2048
- base address: 0x10000000
- kernel offset: 0x00008000
- ramdisk offset: 0x01000000
- tags offset: 0x00000100
- board: SRPOL30A000KU
- kernel payload size: 14,169,904 bytes
- ramdisk payload size: 2,645,706 bytes
- DT image size: 460,800 bytes
- ramdisk source: `boot/ramdisk.packed`
- DT image source: `boot/dt.img`
- stock device is non-A/B.

## Current build evidence
- The CI build completed successfully for the T536 defconfig, DTB rev00, and `Image.gz`.
- The generated `Image.gz` decompresses successfully; its uncompressed ARM64 Image header has the expected `ARM\\x64` magic at offset 0x38.
- The generated rev00 DTB has the expected flattened-device-tree magic `0xd00dfeed` and a self-consistent total-size field.
- The generated uncompressed Image is 14,169,392 bytes, 512 bytes smaller than the stock kernel payload size in `boot/img_info`. This difference must be understood before treating the replacement as equivalent.
- The stock DT image is 460,800 bytes and the source tree contains four board revisions (00-03). Do not replace the stock DT image with a single DTB until the Samsung DT image container/layout and all board revisions have been verified.
- The stock ramdisk contains device-specific init scripts, fstab, SELinux policy, and kernel modules. Preserve these during the initial repackaging experiment; do not remove or rewrite them casually.

## Next engineering steps
1. Complete a build of matching kernel modules and retain the actual generated `.config` and `Module.symvers`.
2. Build and inspect DTBs for all four board revisions (00-03), compare against stock DTB data, and determine the exact Samsung `dt.img` layout.
3. Repack a *test-only* boot image using the rebuilt kernel plus the untouched stock ramdisk and stock `dt.img`, with the verified legacy boot header values above.
4. Parse the resulting boot image and compare its header, component sizes, offsets, and hashes against stock.
5. Only after packaging validation, investigate recovery/bootloader compatibility and a safe restore path. No flashing until a complete backup and verified recovery route exist.

## Safety boundary
The successful CI build is not proof that the kernel boots on hardware. No boot, recovery, system, userdata, or partition image has been written to the tablet. Never flash a test image without a verified full backup and recovery method.
