DESCRIPTION = "Bayer2Raw conversion Library"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://GPL-COPYING;md5=9450224a11928f85794c948d3539a882"

SRCREV = "006540d1400fd6c75abf5f56c172c57399795926"

SRC_URI = " \
    git://github.com/renesas-rz/bayer2raw.git;protocol=https;branch=main \
"

inherit pkgconfig

DEPENDS = "virtual/libgles2"

S = "${WORKDIR}/git"

PACKAGES = "${PN}-dbg ${PN}-dev ${PN}"

FILES:${PN} = " \
    ${libdir}/* \
    ${prefix}/share/* \
"

FILES:${PN}-dbg = " \
    ${libdir}/.debug \
"

FILES:${PN}-dev = " \
    ${includedir}/* \
"

do_install() {
    install -d ${D}${libdir}
    install -m 755 ${S}/*.so ${D}${libdir}

    install -d ${D}${prefix}/share
    install -m 755 ${S}/bayer.frag ${D}${prefix}/share
    install -m 755 ${S}/bayer.vert ${D}${prefix}/share

    install -d ${D}${includedir}
    install -m 644 ${S}/bayer2raw.h ${D}${includedir}/
}

INSANE_SKIP:${PN} = "ldflags"