SUMMARY = "GStreamer VSP filter plugin"
SECTION = "multimedia"
LICENSE = "LGPL-2.1-or-later"
LIC_FILES_CHKSUM = "file://COPYING.LIB;md5=4fbd65380cdd255951079008b364516c"

COMPATIBLE_MACHINE = "(hihope-rzg2h|hihope-rzg2n)"

RENESAS_VSPFILTER_URL ?= "git://github.com/renesas-rz/rzg_gstreamer_vspfilter.git;protocol=https;branch=main"

SRC_URI = "${RENESAS_VSPFILTER_URL}"

SRCREV = "99c46ab3f9efa5c20ef51e2864a277379008a07e"

S = "${WORKDIR}/git"

inherit meson pkgconfig

DEPENDS += "gstreamer1.0 gstreamer1.0-plugins-base pkgconfig"

EXTRA_AUTORECONF:append = " -I ${STAGING_DATADIR}/aclocal"

EXTRA_OEMESON += " \
    -Dboard=${MACHINE} \
"

FILES:${PN} = " \
    ${libdir}/gstreamer-1.0/libgstvspfilter.so \
    ${sysconfdir}/gstvspfilter.conf \
    ${sysconfdir}/profile.d/vspfilter-setting.sh \
"

FILES:${PN}-dev = "${libdir}/gstreamer-1.0/libgstvspfilter.la"

FILES:${PN}-staticdev = "${libdir}/gstreamer-1.0/libgstvspfilter.a"

FILES:${PN}-dbg = " \
    ${libdir}/gstreamer-1.0/.debug \
    ${prefix}/src \
"

RDEPENDS:${PN} = "kernel-module-vsp2driver gstreamer1.0 gstreamer1.0-plugins-base"
