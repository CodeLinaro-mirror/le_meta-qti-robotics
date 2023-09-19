inherit ${@bb.utils.contains("BASEMACHINE", "qcs6490", "ros_distro_foxy", "ros_distro_humble", d)}
inherit ros_component

DESCRIPTION = "RealSense Camera description package for Intel 3D D400 cameras"
AUTHOR = "Doron Hirshberg <doron.hirshberg@intel.com>"
ROS_AUTHOR = "Doron Hirshberg <doron.hirshberg@intel.com>"
HOMEPAGE = "https://wiki.ros.org/realsense2_camera"
SECTION = "devel"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://package.xml;beginline=8;endline=8;md5=12c26a18c7f493fdc7e8a93b16b7c04f"

ROS_CN = "realsense2_camera"
ROS_BPN = "realsense2_description"

ROS_BUILD_DEPENDS = " \
    rclcpp \
    rclcpp-components \
    realsense2-camera-msgs \
"

ROS_BUILDTOOL_DEPENDS = " \
    ament-cmake-native \
"

ROS_EXPORT_DEPENDS = " \
    rclcpp \
    rclcpp-components \
    realsense2-camera-msgs \
"

ROS_BUILDTOOL_EXPORT_DEPENDS = ""

ROS_EXEC_DEPENDS = " \
    launch-ros \
    rclcpp \
    rclcpp-components \
    realsense2-camera-msgs \
    xacro \
"

# Currently informational only -- see http://www.ros.org/reps/rep-0149.html#dependency-tags.
ROS_TEST_DEPENDS = " \
    ament-lint-auto \
    ament-lint-common \
"

DEPENDS = "${ROS_BUILD_DEPENDS} ${ROS_BUILDTOOL_DEPENDS}"
# Bitbake doesn't support the "export" concept, so build them as if we needed them to build this package (even though we actually
# don't) so that they're guaranteed to have been staged should this package appear in another's DEPENDS.
DEPENDS += "${ROS_EXPORT_DEPENDS} ${ROS_BUILDTOOL_EXPORT_DEPENDS}"

RDEPENDS:${PN} += "${@bb.utils.contains('DISTRO_FEATURES', 'meta-ros2', "${ROS_EXEC_DEPENDS}", "", d)}"

# matches with: https://github.com/IntelRealSense/realsense-ros-release/archive/release/foxy/realsense2_description/3.2.2-1.tar.gz
ROS_BRANCH ?= "branch=release/foxy/realsense2_description"
SRC_URI = "git://github.com/IntelRealSense/realsense-ros-release;${ROS_BRANCH};protocol=https"
SRCREV = "9cc78ffc3a34206b8d60fcda1dd4fb6013e9668b"
S = "${WORKDIR}/git"

ROS_BUILD_TYPE = "ament_cmake"

inherit ros_${ROS_BUILD_TYPE}

do_package_qa[noexec] = "${@bb.utils.contains('DISTRO_FEATURES', 'meta-ros2', "0", "1", d)}"
PACKAGEFUNCS:remove = "${@bb.utils.contains('DISTRO_FEATURES', 'meta-ros2', "", "read_shlibdeps", d)}"
