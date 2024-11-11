inherit ros_distro_humble
inherit ros_component

SUMMARY = "Driver for realman robot arm"
HOMEPAGE = "https://github.com"
SECTION = "libs"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=89aea4e17d99a7cacdbeed46a0096b10"

inherit cmake pkgconfig ccache

SRC_URI = "git://github.com/RealManRobot/ros2_rm_robot.git;protocol=https;branch=humble \
		file://0001-add-realman-gripper-patch.patch \
"

SRCREV = "bc4c5259cc5ccd2558a0e128a5bd7b96c64b0199"
S = "${WORKDIR}/git/rm_driver"

PATCH_DIR = "${WORKDIR}/git/"

do_patch() {
    cd ${PATCH_DIR}
    patch -p1 < ${WORKDIR}/0001-add-realman-gripper-patch.patch
}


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
    realman-interface \
    sensor-msgs \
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

ROS_EXEC_DEPENDS = " \
    realman-interface \
"

DEPENDS += " \
    ament-cmake-native \
    ament-cmake \
    ${ROS_BUILD_DEPENDS} \
    ${ROS_BUILDTOOL_DEPENDS} \
"

RDEPENDS:${PN} = " \
    realman-interface \
"

inherit ros_${ROS_BUILD_TYPE}

FILES:${PN} += "${libdir}/*"
FILES:${PN} += "${bindir}/*"

do_compile:prepend() {
    cd ${GIT_CEILING_DIRECTORIES}/git/rm_driver/lib
    rm -rf libRM_Service.so*
    tar -jxvf  linux_arm_service_release*
}

do_install:append() {
    install -m 0755 -d ${D}${libdir}
    install -m 0755 ${S}/lib/libRM* ${D}${libdir}
}

do_package_qa[noexec] = "1"

inherit robotics-package

