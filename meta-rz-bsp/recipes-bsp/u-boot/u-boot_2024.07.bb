require u-boot-renesas.inc

COMPATIBLE_MACHINE = "(rzg2l-family|rzv2h-family|rzv2n-family|rzt2h-family|rzt2n-family|rzg3e-family|rzg3s-family|rzg3l-family|rzg2h-family)"

UBOOT_URI = "git://github.com/renesas-rz/renesas-u-boot-cip.git;protocol=https;nobranch=1"
UBOOT_REV ?= "013e59f7aebc067f1018ab51c53563ab2854366c"
UBOOT_REV:rzg3l-family = "16e6324c9125c6c99e762214137c47d9d7b3ea7f"
UBOOT_REV:rzt2n-family = "31c1863dae0ad16fb0adb847dbb193cdac3b545b"

PV="2024.07+git${SRCPV}"

LIC_FILES_CHKSUM = "file://Licenses/README;md5=2ca5f2c35c8cc335f0a19756634782f1"

FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"
SRC_URI:append:rzg2h-family = " \
        ${@oe.utils.ifelse("${ECC_FULL}" == "1"," \
        file://0001-board-hihope-rzg2-reduce-memory-to-reserve-for-USB-m.patch \
        ", "")} \
	file://0001-board-renesas-Introduce-detect-soc_id-and-board_rev.patch \
	file://0002-board-rzg-common-do-not-relocate-fdt-when-enable-ECC.patch \
"

do_deploy_srec() {
    if [ -n "${UBOOT_CONFIG}" ]
    then
        for config in ${UBOOT_MACHINE}; do
            i=$(expr $i + 1);
            for type in ${UBOOT_CONFIG}; do
                j=$(expr $j + 1);
                if [ $j -eq $i ]
                then
                    install -m 644 ${B}/${config}/${UBOOT_SREC} \
                        ${DEPLOYDIR}/u-boot-elf-${type}-${PV}-${PR}.${UBOOT_SREC_SUFFIX}
                    cd ${DEPLOYDIR}
                    ln -sf \
                        u-boot-elf-${type}-${PV}-${PR}.${UBOOT_SREC_SUFFIX} \
                        u-boot-elf-${type}.${UBOOT_SREC_SUFFIX}
                fi
            done
            unset j
        done
        unset i
    else
        install -m 644 ${B}/${UBOOT_SREC} ${DEPLOYDIR}/${UBOOT_SREC_IMAGE}
        cd ${DEPLOYDIR}
        rm -f ${UBOOT_SREC} ${UBOOT_SREC_SYMLINK}
        ln -sf ${UBOOT_SREC_IMAGE} ${UBOOT_SREC_SYMLINK}
        ln -sf ${UBOOT_SREC_IMAGE} ${UBOOT_SREC}
    fi
}

do_deploy:append:rzg2l-family() {
	do_deploy_srec
}

do_deploy:append:rzg2h-family() {
	 do_deploy_srec
}
