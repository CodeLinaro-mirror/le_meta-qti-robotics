inherit robotics-package

RDEPENDS:${PN} = "${@bb.utils.contains('BASEMACHINE', 'qcm6490', '${ROS_EXEC_DEPENDS}', '', d)}"
do_package_qa[noexec] = "${@bb.utils.contains('BASEMACHINE', 'qcm6490', "1", "0", d)}"
PACKAGEFUNCS:remove = "${@bb.utils.contains('BASEMACHINE', 'qcm6490', 'read_shlibdeps', "", d)}"

PACKAGES = "qirf-${PN}"
