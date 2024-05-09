inherit robotics-package

FILESEXTRAPATHS:prepend := "${THISDIR}/${BPN}:"
SRC_URI += "file://0001-Modify-realsense2-camera-CMakeLists.txt.patch"

RDEPENDS:${PN} = "${@bb.utils.contains('BASEMACHINE', 'qcm6490', '${ROS_EXEC_DEPENDS}', '', d)}"
do_package_qa[noexec] = "${@bb.utils.contains('BASEMACHINE', 'qcm6490', "1", "0", d)}"
PACKAGEFUNCS:remove = "${@bb.utils.contains('BASEMACHINE', 'qcm6490', 'read_shlibdeps', "", d)}"

PACKAGES = "qirf-${PN}"
