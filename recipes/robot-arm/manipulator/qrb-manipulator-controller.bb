SUMMARY = "Library for manipulator controller"
SECTION = "libs"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/BSD-3-Clause-Clear;md5=7a434440b651f4a472ca93716d01033a"

inherit ros_component
inherit ros_distro_humble

FILESPATH =+ "${WORKSPACE}/robotics/robotics-capacity:"

SRC_URI = "file://robot-arm/qrb_manipulator_controller"
S = "${WORKDIR}/robot-arm/qrb_manipulator_controller"

ROS_BUILD_TYPE = "ament_cmake"

ROS_BUILD_DEPENDS = " \
    rclcpp \
    ament-cmake \
    geometry-msgs \
    std-msgs \
    lebai-sdk \
    libeigen \
"

ROS_BUILDTOOL_DEPENDS = " \
    ament-cmake-auto-native \
    ament-cmake-ros-native \
    rosidl-adapter-native \
    ament-cmake-native \
"

ROS_BUILDTOOL_DEPENDS += " \
    ament-cmake-gmock \
    ament-cmake-gtest \
    ament-cmake-pytest \
    ament-cmake-ros \
    python3-numpy-native \
    rosidl-adapter-native \
    rosidl-generator-c-native \
    rosidl-generator-cpp-native \
    rosidl-generator-py-native \
    rosidl-typesupport-cpp-native \
    rosidl-typesupport-fastrtps-c-native \
    rosidl-typesupport-fastrtps-cpp-native \
    rosidl-typesupport-introspection-cpp-native \
"

ROS_EXEC_DEPENDS = " \
    geometry-msgs \
	lebai-sdk \
"

DEPENDS += " \
    ${ROS_BUILD_DEPENDS} \
    ${ROS_BUILDTOOL_DEPENDS} \
"

RDEPENDS:${PN} += " \
    ${ROS_EXEC_DEPENDS} \
"

FILES:${PN} += "${libdir}/*"
FILES:${PN} += "${bindir}/*"

ROS_BUILD_TYPE = "ament_cmake"
inherit ros_${ROS_BUILD_TYPE}
inherit robotics-package
