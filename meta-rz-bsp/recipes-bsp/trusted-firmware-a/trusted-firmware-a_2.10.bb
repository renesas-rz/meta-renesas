require trusted-firmware-a-renesas.inc

COMPATIBLE_MACHINE = "(rzg2l-family|rzv2h-family|rzv2n-family|rzt2h-family|rzt2n-family|rzg3e-family|rzg3s-family|rzg3l-family|rzg2h-family)"

LIC_FILES_CHKSUM = "file://${WORKDIR}/git/docs/license.rst;md5=b2c740efedc159745b9b31f88ff03dde"
PV = "2.10+git${SRCPV}"

S = "${WORKDIR}/git"

TFA_URI ?= "git://github.com/renesas-rz/rzg_trusted-firmware-a.git;protocol=https"
TFA_REV ?= "26356f1dd8ca6d1b1b3aa5b92aba476ba970acfb"
TFA_REV:rzg3l-family = "c06209f12ff5d3a94e674a7f46fd01ec76356928"
TFA_REV:rzt2n-family = "a2024b4caaf1451bd40c88d123b4febc0b3b39a9"

SRC_URI = "${TFA_URI};nobranch=1"
SRCREV = "${TFA_REV}"

BUILD_DIR = "${B}/${TFA_PLATFORM}"
BUILD_DIR .= "/${@'debug' if d.getVar("TFA_DEBUG") == '1' else 'release'}"

EXTRA_OEMAKE:append:rzg2l-family = " FIP_ALIGN=16 ${ECC_FLAGS}"
EXTRA_OEMAKE:append:rzg3e-family = " PLAT_SYSTEM_SUSPEND=1"
EXTRA_OEMAKE:append:rzg3l-family = " PLAT_SYSTEM_SUSPEND=vbat"
EXTRA_OEMAKE:append:rzt2h-family = " ${ECC_FLAGS}"

# For RZ/G2H/N
EXTRA_OEMAKE:append:hihope-rzg2h = " LSI=G2H RCAR_DRAM_SPLIT=2 RCAR_DRAM_LPDDR4_MEMCONF=1 RCAR_DRAM_CHANNEL=5 SPD=none"
EXTRA_OEMAKE:append:hihope-rzg2n = " LSI=G2N SPD=none"
LOSSY_ENABLE ?= "1"
ATFW_OPT_LOSSY = "${@oe.utils.conditional('LOSSY_ENABLE', '1', ' RCAR_LOSSY_ENABLE=1', '', d)}"
EXTRA_OEMAKE:append:hihope-rzg2n = " ${@oe.utils.conditional('USE_ECC', '1', ' LIFEC_DBSC_PROTECT_ENABLE=0 RZG_DRAM_ECC=1', ' ${ATFW_OPT_LOSSY}', d)}"
EXTRA_OEMAKE:append:hihope-rzg2h = " ${@oe.utils.conditional('USE_ECC', '1', ' LIFEC_DBSC_PROTECT_ENABLE=0 RCAR_DRAM_SPLIT=0 RZG_DRAM_ECC=1', ' ${ATFW_OPT_LOSSY}', d)}"
EXTRA_OEMAKE:append:rzg2h-family = " RZG_DRAM_ECC_FULL=${ECC_FULL}"
EXTRA_OEMAKE:append:rzg2h-family = " RCAR_RPC_HYPERFLASH_LOCKED=0"

PMIC_BUILD_DIR = "${S}/build_pmic"

do_compile:append:rzg2l-family() {
	if [ "${PMIC_SUPPORT}" = "1" ]; then
		for T in ${TFA_BUILD_TARGET}; do
			oe_runmake PLAT=${TFA_PLATFORM} ${TFA_PMIC_EXTRA_OEMAKE} BUILD_PLAT=${PMIC_BUILD_DIR} -C ${S} $T
		done
	fi
}

do_compile:append:rzg2h-family() {
	for T in ${TFA_BUILD_TARGET}; do
		oe_runmake ${TFA_PLATFORM} PLAT=${TFA_PLATFORM} -C ${S} $T
	done
}

do_install:append:rzg2l-family() {
	if [ "${PMIC_SUPPORT}" = "1" ]; then
		install -m 0644 ${PMIC_BUILD_DIR}/bl2.bin ${D}/firmware/bl2-${TFA_PLATFORM}_pmic.bin
		install -m 0644 ${PMIC_BUILD_DIR}/bl31.bin ${D}/firmware/bl31-${TFA_PLATFORM}_pmic.bin
		install -m 0644 ${PMIC_BUILD_DIR}/fip.bin ${D}/firmware/fip-${TFA_PLATFORM}_pmic.bin
	fi
}

do_deploy:append:rzg2l-family() {
	if [ "${PMIC_SUPPORT}" = "1" ]; then
		cp -rf ${D}/firmware/*pmic.bin ${DEPLOYDIR}/
	fi
}

do_deploy:append:rzg2h-family() {
	install -m 0644 ${B}/${TFA_PLATFORM}/release/bl2.bin ${DEPLOYDIR}/bl2-${MACHINE}.bin
	install -m 0644 ${B}/${TFA_PLATFORM}/release/bl2.srec ${DEPLOYDIR}/bl2-${MACHINE}.srec
	install -m 0644 ${B}/${TFA_PLATFORM}/release/bl31.srec ${DEPLOYDIR}/bl31-${MACHINE}.srec
	install -m 0644 ${B}/${TFA_PLATFORM}/release/bl31.bin ${DEPLOYDIR}/bl31-${MACHINE}.bin
	install -m 0644 ${S}/tools/renesas/rzg_layout_create/bootparam_sa0.srec ${DEPLOYDIR}/bootparam_sa0.srec
	install -m 0644 ${S}/tools/renesas/rzg_layout_create/bootparam_sa0.bin ${DEPLOYDIR}/bootparam_sa0.bin
	install -m 0644 ${S}/tools/renesas/rzg_layout_create/cert_header_sa6.srec ${DEPLOYDIR}/cert_header_sa6.srec
	install -m 0644 ${S}/tools/renesas/rzg_layout_create/cert_header_sa6.bin ${DEPLOYDIR}/cert_header_sa6.bin
}

addtask deploy before do_build after do_compile

