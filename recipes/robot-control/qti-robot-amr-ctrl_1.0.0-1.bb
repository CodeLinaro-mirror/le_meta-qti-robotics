inherit ${@bb.utils.contains("BASEMACHINE", "qcs6490", "ros_distro_foxy", "ros_distro_humble", d)}
inherit ros_superflore_generated

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://package.xml;beginline=7;endline=7;md5=52ca38c4529ed91857909f376825b021"

DEPENDS += " \
    ament-cmake-native \
    geometry-msgs \
    rclcpp \
    rclcpp-action \
    sensor-msgs \
    std-msgs \
    std-srvs \
    tf2 \
    tf2-ros \
    tf2-geometry-msgs \
    rclpy \
    nav2-msgs \
    rosidl-default-generators \
    joint-state-publisher \
"

RDEPENDS:${PN} += " \
    rosidl-default-runtime \
    joint-state-publisher \
"

FILESPATH =+ "${TOPDIR}/workspace/src/vendor/qcom/opensource/robotics-oss/robot-control/:"
SRC_URI = "file://qti_robot_amr_ctrl/"
S = "${WORKDIR}/qti_robot_amr_ctrl"

ROS_BUILD_TYPE = "ament_cmake"

inherit ros_${ROS_BUILD_TYPE}
