SUMMARY = "Library for the qcom-robotic-controller user driver"
SECTION = "libs"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/BSD-3-Clause-Clear;md5=7a434440b651f4a472ca93716d01033a"

inherit cmake pkgconfig ccache

FILESPATH =+ "${TOPDIR}/workspace/src/vendor/qcom/opensource/robotics-oss:"
SRC_URI = "file://qrc/libqrc-udriver"
S = "${WORKDIR}/qrc/libqrc-udriver"

DEPENDS = "libgpiod"

FILES:${PN} += "${pkg_dest}/${libdir}/${PN}.so.*"

INSANE_SKIP:${PN} += "installed-vs-shipped"
do_package_qa[noexec] = "1"

