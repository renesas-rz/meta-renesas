LICENSE = "MIT"
LIC_FILES_CHKSUM = " \
    file://COPYING.MIT;md5=30a99e0d36a3da1f5cf93c070ad7888a \
"

require include/rz-distro-common.inc

VSPMIF_LIB_URL = "git://github.com/renesas-rz/vspmif_lib"
BRANCH = "main"
SRCREV = "7aa74b5c9e8a625544159f4ae93e483c66963ddf"

SRC_URI = "${VSPMIF_LIB_URL};branch=${BRANCH};protocol=https"

# This module is machine specific.
PACKAGE_ARCH = "${MACHINE_ARCH}"
