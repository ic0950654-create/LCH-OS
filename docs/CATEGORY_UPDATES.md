# LCH OS category update design

## Purpose
Show issue fixes and improvements by category so a future updater can deliver only the relevant, compatible component instead of replacing the entire OS.

## Categories
- system: OS framework and core services
- apps: LCH built-in applications
- design: launcher, icons, themes and visual resources
- security: security fixes
- performance: memory, battery and responsiveness
- network: Wi-Fi, Bluetooth and connectivity
- compatibility: SM-T536 / Android 6.0.1 device compatibility

## Update record format
Each release record should contain:
- id: unique release identifier
- category: one of the category keys above
- title and description
- version and release date
- minimum OS version and supported device identifiers
- severity: info, recommended, important, or critical
- package URL and SHA-256 digest
- signing certificate identity
- release notes and rollback instructions

## Safe update rules
1. Check exact model, current build, OS version and component version before offering a package.
2. Verify HTTPS transport, package signature and SHA-256 before installation.
3. Install only the selected category/component when its dependencies are satisfied.
4. Never install a boot image, recovery image, modem, partition image or full ROM from this preview updater.
5. Keep a backup and a tested recovery path before any future system-level update.
6. If verification fails, stop and show a clear error; never bypass signature checks.
7. Show release notes, size, risk level and confirmation before installation.

## Current implementation
The Android preview app supports category selection and displays example update entries. It does not connect to an update server, download packages, verify signatures, or install updates. Entries are demonstrations only.
