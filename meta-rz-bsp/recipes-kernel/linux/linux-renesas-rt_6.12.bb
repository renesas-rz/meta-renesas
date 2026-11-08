DESCRIPTION = "RT Linux kernel from the Renesas RZ BSP based on linux-6.12.y-cip"

require recipes-kernel/linux/linux-yocto.inc
require linux-renesas.inc

LINUX_VERSION ?= "6.12.59-cip14"
LINUX_VERSION:rzt2n-family= "6.12.63-cip15"
KBUILD_DEFCONFIG ?= "defconfig"
KCONFIG_MODE ?= "alldefconfig"

KERNEL_URL ?= "git://github.com/renesas-rz/rz_linux-cip.git"

KERNEL_BRANCH ?= "rz-6.12-cip14-rt"
KERNEL_REV ?= "0c2ba36bf6540c4d2a0343f80ca5d52b36d010b5"
KERNEL_BRANCH:rzt2n-family= "rz-6.12-cip15-rt"
KERNEL_REV:rzt2n-family= "d722b4bad37466d10670c154aec8c7c0bcfbe331"
