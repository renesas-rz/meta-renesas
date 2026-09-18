SUMMARY = "GStreamer VSPM filter plugin"
SECTION = "multimedia"
LICENSE = "LGPL-2.0-only"
DEPENDS = "gstreamer1.0 gstreamer1.0-plugins-base pkgconfig vspmif-user-module kernel-module-vspm kernel-module-mmngr mmngr-user-module mmngrbuf-user-module"
RDEPENDS:${PN} = "gstreamer1.0 gstreamer1.0-plugins-base vspmif-user-module kernel-module-mmngr mmngr-user-module mmngrbuf-user-module"
LIC_FILES_CHKSUM = "file://COPYING.LIB;md5=6762ed442b3822387a51c92d928ead0d"
inherit autotools pkgconfig

GST_PLUGIN_VSPMFILTER_URL = "git://github.com/renesas-rz/rzg_gstreamer_vspmfilter"

# Merged plugin (ISU+VSP, runtime auto-detect) - one binary for both boards
BRANCH ?= "main"

SRC_URI = " \
    ${GST_PLUGIN_VSPMFILTER_URL};protocol=https;branch=${BRANCH} \
"

SRCREV ?= "675169df1d070fe7794379fee22e788380f81681"

S = "${WORKDIR}/git"
PV = "1.22.12"

FILES:${PN} = " \
    ${libdir}/gstreamer-1.0/libgstvspmfilter.so \
"

FILES:${PN}-dev = "${libdir}/gstreamer-1.0/libgstvspmfilter.la"
FILES:${PN}-staticdev = "${libdir}/gstreamer-1.0/libgstvspmfilter.a"
FILES:${PN}-dbg = " \
    ${libdir}/gstreamer-1.0/.debug \
    ${prefix}/src"
