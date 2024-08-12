inherit pkgconfig cmake

DESCRIPTION = "QRB Vision Service library"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/robotics/robotics-service:"
SRC_URI  = "file://qrb_vision_manager"

S = "${WORKDIR}/qrb_vision_manager"

DEPENDS = " \
    opencv \
    zbar \
    yaml-cpp \
"

FILES:${PN} += "${libdir}"
FILES:${PN} += "${includedir}"

FILES:${PN}-dbg += "${libdir}/.debug"

inherit robotics-package

