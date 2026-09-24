RDEPENDS:packagegroup-gstreamer1.0-plugins += " \
        ${@bb.utils.contains('LICENSE_FLAGS_ACCEPTED', \
        'commercial_gstreamer1.0-omx', \
        'gstreamer1.0-omx', '', d)} \
"