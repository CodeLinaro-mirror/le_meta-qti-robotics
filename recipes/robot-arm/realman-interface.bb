inherit ros_distro_humble
inherit ros_component
inherit robotics-package

SUMMARY = "Interface for realman robot arm"
HOMEPAGE = "https://github.com"
SECTION = "libs"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=89aea4e17d99a7cacdbeed46a0096b10"

inherit cmake pkgconfig ccache
SRC_URI = "git://github.com/RealManRobot/ros2_rm_robot.git;protocol=https;branch=humble"

S = "${WORKDIR}/git/rm_ros_interfaces"

SRCREV = "bc4c5259cc5ccd2558a0e128a5bd7b96c64b0199"

ROS_BUILD_TYPE = "ament_cmake"

ROS_BUILD_DEPENDS = " \
    rclcpp \
    rclcpp-components \
    ament-cmake \
    rosidl-default-generators \
    geometry-msgs \
    builtin-interfaces \
    std-msgs \
    python3-numpy \
"

ROS_BUILDTOOL_DEPENDS = " \
    ament-cmake-auto-native \
    ament-cmake-ros-native \
    rosidl-generator-py-native \
    rosidl-generator-c-native \
    rosidl-generator-cpp-native \
    rosidl-typesupport-cpp-native \
    rosidl-typesupport-fastrtps-c-native \
    rosidl-typesupport-fastrtps-cpp-native \
    rosidl-typesupport-introspection-cpp-native \
"

ROS_BUILDTOOL_DEPENDS += " \
    ament-cmake-gmock \
    ament-cmake-gtest \
    ament-cmake-pytest \
    ament-cmake-ros \
    python3-numpy-native \
"

DEPENDS += " \
    ament-cmake-native \
    ament-cmake \
    ${ROS_BUILD_DEPENDS} \
    ${ROS_BUILDTOOL_DEPENDS} \
"

ROS_EXEC_DEPENDS = " \
    std-msgs \
"

RDEPENDS:${PN} = " \
    ${ROS_EXEC_DEPENDS} \
"

RDEPENDS:${PN}:remove = " \
    gcc \
    libfastcdr1 \
    libgcc-s1 \
    rcutils \
    rosidl-runtime-c \
    rosidl-typesupport-c \
    rosidl-typesupport-cpp \
    rosidl-typesupport-fastrtps-c \
    rosidl-typesupport-fastrtps-cpp \
    rosidl-typesupport-introspection-c \
    rosidl-typesupport-introspection-cpp \
"

inherit ros_${ROS_BUILD_TYPE}

FILES:${PN} += "${libdir}/*"
FILES:${PN} += "${bindir}/*"

do_package_qa[noexec] = "1"
