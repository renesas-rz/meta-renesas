FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}/:"

SRC_URI:remove = "https://gstreamer.freedesktop.org/src/gst-plugins-base/gst-plugins-base-${PV}.tar.xz"

SRC_URI:append = " \
    git://github.com/renesas-rz/gst-plugins-base.git;branch=RZ/1.22.12;protocol=https \
"
SRCREV = "f7e51cf4c888dd3111bd5e5f3e8795f64f02ccb9"

S  = "${WORKDIR}/git"

FILES:${PN}:append = " ${sysconfdir}/gstpbfilter.conf"


