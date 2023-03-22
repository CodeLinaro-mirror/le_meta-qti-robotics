DESCRIPTION = "path-planning module"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"
inherit cmake

PR = "r0"
PV = "1.0"

S = "${WORKDIR}/vendor/qcom/opensource/robotics-oss/navigation-stack/path-planning"
FILESPATH = "${TOPDIR}/workspace/src:"
SRC_URI = "file://vendor/qcom/opensource/robotics-oss/navigation-stack/path-planning/"

FILES:${PN} += "/data/pathplan/*"

PACKAGES = "${PN}"

do_install() {
    dest=/data/pathplan/
    install -d ${D}${dest}
    cp -rf ${S}/* ${D}${dest}
}
