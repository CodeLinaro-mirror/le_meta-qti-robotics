inherit ${@bb.utils.contains("BASEMACHINE", "qcs6490", "ros_distro_foxy", "ros_distro_humble", d)}
inherit ros_superflore_generated

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://package.xml;beginline=7;endline=7;md5=52ca38c4529ed91857909f376825b021"

ROS_EXEC_DEPENDS = " \
    geometry-msgs \
    rclpy \
"

RDEPENDS:${PN} += "${@bb.utils.contains('DISTRO_FEATURES', 'meta-ros2', "${ROS_EXEC_DEPENDS}", "", d)}"

FILESPATH =+ "${TOPDIR}/workspace/src/vendor/qcom/opensource/robotics-oss/robot-control/:"
SRC_URI = "file://qti_robot_keyboard/"
S = "${WORKDIR}/qti_robot_keyboard"

ROS_BUILD_TYPE = "ament_python"

inherit ros_${ROS_BUILD_TYPE}

do_package_qa[noexec] = "${@bb.utils.contains('DISTRO_FEATURES', 'meta-ros2', "0", "1", d)}"
PACKAGEFUNCS:remove = "${@bb.utils.contains('DISTRO_FEATURES', 'meta-ros2', "", "read_shlibdeps", d)}"
RDEPENDS:${PN}:remove = "${@bb.utils.contains('DISTRO_FEATURES', 'meta-ros2', "", "${PYTHON_PN}-core", d)}"