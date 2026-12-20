# GCC 4.9 Toolchain Research

## Confirmed from the T536 kernel source

Repository: `moooonje/matisse10wifikx_kernel`  
Kernel version: Linux 3.18.14  
Target architecture: ARM64

The kernel's top-level `Makefile` sets:

```make
ARCH = arm64
CROSS_COMPILE = /home/sunny/build/toolchain/aarch64-linux-android-4.9/bin/aarch64-linux-android-
```

This is direct evidence that the original maintainer used an AArch64 Android GCC 4.9 cross-toolchain. The absolute path is specific to the maintainer's computer and must not be copied into CI unchanged.

The same Makefile defines the compiler and binutils through the `CROSS_COMPILE` prefix, so a build runner can provide its own toolchain path using a command-line override. This needs to be verified in the first CI run.

## Toolchain source candidates

- Android's historical prebuilt toolchain path is `platform/prebuilts/gcc/linux-x86/aarch64/aarch64-linux-android-4.9`.
- The Android NDK documentation/source identifies the toolchain name as `aarch64-linux-android-4.9`.
- A public mirror may be used only after checking its provenance, license files, archive integrity, and executable architecture. Prefer the Android upstream source or a verifiable mirror.

## Proposed CI build sequence (not yet executed)

1. Check out the T536 kernel source at a pinned commit.
2. Install host build dependencies on an Ubuntu x86_64 runner.
3. Download and verify the AArch64 Android GCC 4.9 toolchain.
4. Set `ARCH=arm64` and `CROSS_COMPILE=<toolchain>/bin/aarch64-linux-android-`.
5. Run `make matisse10wifi_00_defconfig`.
6. Build the T536 DTS/DTB explicitly after checking its include dependencies and the kernel DTS Makefile rules.
7. Run the kernel build and retain the complete log.
8. Upload only diagnostic build artifacts; do not package or flash a boot image until the boot image header, ramdisk, DTB placement, and device-specific packaging are verified.

## Important limitations

- Finding GCC 4.9 in the Makefile is strong evidence of the intended compiler family, not proof that the build succeeds with a particular downloaded archive.
- The source tree's existing `build_kernel.sh` does not pin or download a toolchain and does not package an Android `boot.img`.
- A successful kernel or DTB compile would not prove that the tablet can boot it.
- No firmware is being flashed and no device partitions are being changed during this research.

## Upstream historical pin identified

The Android Open Source Project (AOSP) published this exact toolchain under:

`platform/prebuilts/gcc/linux-x86/aarch64/aarch64-linux-android-4.9`

AOSP tag `android-7.1.2_r38` resolves to toolchain commit:

`6ca6746f5fafd7d1b162451dce2ae40741529e9e`

This gives us an upstream, versioned source rather than relying on an unknown third-party download. The toolchain was later removed from Google's current branch when Android moved to LLVM, so CI must explicitly use the historical tag/commit and confirm the archive/download method before building. The exact tag is a candidate pin, not yet tested against the T536 kernel.

## T536 DTB build-rule finding

The T536 DTS file exists in the kernel source, but it is not listed in `arch/arm64/boot/dts/Makefile` under the Exynos7870 DTB list. The ARM64 Makefile does define a generic `%.dtb` target rule, so an explicit target build may be possible without adding the board to the default list:

`arch/arm64/boot/dts/exynos7870-matisse10wifi_kor_open_00.dtb`

This is a build-target candidate only. The first CI run must test whether Kbuild resolves the target and all DTSI includes correctly. The default `make` target builds `Image.gz` and the default DTB list; it will not automatically include this T536 DTB based on the current DTS Makefile.
