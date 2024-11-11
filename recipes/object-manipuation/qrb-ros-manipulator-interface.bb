inherit ros_distro_humble
inherit ros_superflore_generated

DESCRIPTION = "Manipulator Interface ROS2 package"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/BSD-3-Clause-Clear;md5=7a434440b651f4a472ca93716d01033a"

ROS_BUILD_DEPENDS = " \
    ament-cmake-native \
    ament-cmake \
    rosidl-default-generators \
    geometry-msgs \
    action-msgs \
"

ROS_BUILDTOOL_DEPENDS = " \
    rosidl-default-generators-native \
"

ROS_EXEC_DEPENDS = " \
    rosidl-default-runtime \
    geometry-msgs \
"

DEPENDS = "${ROS_BUILD_DEPENDS} ${ROS_BUILDTOOL_DEPENDS}"

RDEPENDS:${PN} += "${ROS_EXEC_DEPENDS}"

FILESPATH =+ "${WORKSPACE}/robotics/robotics-service/object-manipulation:"
SRC_URI = "file://qrb-ros-manipulator-interface"
S = "${WORKDIR}/qrb-ros-manipulator-interface"

ROS_BUILD_TYPE = "ament_cmake"

inherit ros_${ROS_BUILD_TYPE} robotics-package
