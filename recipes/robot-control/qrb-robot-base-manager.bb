inherit cmake pkgconfig
inherit robotics-package

DESCRIPTION = "Robot base manager shared library"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/BSD-3-Clause-Clear;md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/robotics/robotics-capacity:"
SRC_URI = "file://robot-control/qrb_robot_base_manager"
S = "${WORKDIR}/robot-control/qrb_robot_base_manager"

DEPENDS = "libqrc"

RDEPENDS:${PN} += "libqrc"

def config_debug_flag(d):
    distro = d.getVar("DISTRO")
    if "debug" in distro :
        return "-DENABLE_TEST=1"
    return ""

EXTRA_OECMAKE += "${@config_debug_flag(d)}"
