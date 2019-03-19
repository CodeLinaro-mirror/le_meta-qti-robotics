DESCRIPTION = "path-planning module"
LICENSE = "BSD"
inherit cmake

FILESPATH =+ "${WORKSPACE}/vendor/qcom/opensource/robotics-oss:"
S = "${WORKDIR}/vendor/qcom/opensource/robotics-oss/navigation-stack/path-planning/"
SRC_DIR = "${WORKSPACE}/vendor/qcom/opensource/robotics-oss/navigation-stack/path-planning/"
SRC_URI = "file://navigation-stack/path-planning"

do_install() {
    dest=/data/pathplan/
    install -d ${D}${dest}
    cp -rf ${S}/* ${D}${dest}
}
