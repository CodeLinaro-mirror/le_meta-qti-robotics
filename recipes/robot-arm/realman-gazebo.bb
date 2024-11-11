inherit ros_distro_humble
inherit ros_component

SUMMARY = "Gazebo configuration for realman robot arm"
HOMEPAGE = "https://github.com"
SECTION = "libs"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=89aea4e17d99a7cacdbeed46a0096b10"

inherit cmake pkgconfig ccache
SRC_URI = "git://github.com/RealManRobot/ros2_rm_robot.git;protocol=https;branch=humble"
SRCREV = "bc4c5259cc5ccd2558a0e128a5bd7b96c64b0199"
S = "${WORKDIR}/git/rm_gazebo"

ROS_BUILD_TYPE = "ament_cmake"

ROS_BUILD_DEPENDS = " \
    rclcpp \
    rclcpp-components \
    ament-cmake \
    python3-numpy \
"

ROS_BUILDTOOL_DEPENDS = " \
    ament-cmake-auto-native \
    ament-cmake-ros-native \
    rosidl-adapter-native \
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

DEPENDS += " \
    ament-cmake-native \
    ament-cmake \
    ${ROS_BUILD_DEPENDS} \
    ${ROS_BUILDTOOL_DEPENDS} \
"

RDEPENDS:${PN} += " \
    ament-cmake-native \
    ament-cmake \
"

inherit ros_${ROS_BUILD_TYPE}

FILES:${PN} += "${libdir}/*"
FILES:${PN} += "${bindir}/*"

do_package_qa[noexec] = "1"

inherit robotics-package
