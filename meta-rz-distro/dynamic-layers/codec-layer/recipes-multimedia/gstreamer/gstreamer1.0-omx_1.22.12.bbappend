FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}/:"

SRC_URI:remove = "https://gstreamer.freedesktop.org/src/gst-omx/gst-omx-${PV}.tar.xz"

SRC_URI:append = " \
    git://github.com/renesas-rz/gst-omx.git;branch=RZ/1.22.12;protocol=https \
"
DEPENDS += "codec-user-module mmngrbuf-user-module"

SRCREV = "51e3e4e55edcbc3cc2d6a1ea1610d2123538e6cc"

LIC_FILES_CHKSUM = " \
    file://COPYING;md5=4fbd65380cdd255951079008b364516c \
    file://omx/gstomx.h;beginline=1;endline=22;md5=4b2e62aace379166f9181a8571a14882 \
"

S = "${WORKDIR}/git"

GSTREAMER_1_0_OMX_TARGET = "rz"
GSTREAMER_1_0_OMX_CORE_NAME = "${libdir}/libomxr_core.so"
EXTRA_OEMESON:append = " -Dheader_path=${STAGING_DIR_TARGET}/usr/local/include"

EXTRA_OEMESON:append:rzg2h-family = " -Dwith_lossy_compress=true -Dtarget_board='rzg2h'"
EXTRA_OEMESON:append:rzg3e-family = " -Dtarget_board='rzg3e'"
EXTRA_OEMESON:append:rzg2l-family = " -Dtarget_board='rzg2l'"
EXTRA_OEMESON:append:rzg3l-family = " -Dtarget_board='rzg2l'"
EXTRA_OEMESON:append:rzv2h-family = " -Dtarget_board='rzv2h'"
EXTRA_OEMESON:append:rzv2n-family = " -Dtarget_board='rzv2h'"

RDEPENDS:${PN}:append = " codec-user-module mmngrbuf-user-module"
RDEPENDS:${PN}:remove = "libomxil"
