inherit ${@bb.utils.contains("BASEMACHINE", "qcs6490", "ros_distro_foxy", "ros_distro_humble", d)}
inherit ros_superflore_generated

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://package.xml;beginline=7;endline=7;md5=52ca38c4529ed91857909f376825b021"

DEPENDS += " \
    urdf \
    ament-cmake-native \
"

FILES:${PN} += "/data/"

FILESPATH =+ "${TOPDIR}/workspace/src/vendor/qcom/opensource/robotics-oss/robot-control/:"
SRC_URI = "file://qti_robot_urdf/"
S = "${WORKDIR}/qti_robot_urdf"

ROS_BUILD_TYPE = "ament_cmake"

inherit ros_${ROS_BUILD_TYPE}
