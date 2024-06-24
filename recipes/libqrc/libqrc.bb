SUMMARY = "Library for the qcom-robotic-controller user driver"
SECTION = "libs"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/BSD-3-Clause-Clear;md5=7a434440b651f4a472ca93716d01033a"

inherit cmake pkgconfig ccache

FILESPATH =+ "${WORKSPACE}/robotics/robotics-capacity:"

SRC_URI = "file://qrc/libqrc"
S = "${WORKDIR}/qrc/libqrc"

DEPENDS = "libqrc-udriver"

FILES:${PN} += "${pkg_dest}/${libdir}/${PN}.so.*"

SOLIBS = ".so*"
FILES_SOLIBSDEV = ""

inherit robotics-package
