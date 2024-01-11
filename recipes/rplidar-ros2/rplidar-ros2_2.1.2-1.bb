inherit ${@bb.utils.contains("BASEMACHINE", "qcs6490", "ros_distro_foxy", "ros_distro_humble", d)}
inherit ros_component

DESCRIPTION = "The rplidar ros package, support rplidar A2/A1 and A3/S1"
AUTHOR = "<ros@slamtec.com>"
ROS_AUTHOR = "Slamtec ROS Maintainer <ros@slamtec.com>"
HOMEPAGE = "https://wiki.ros.org"
SECTION = "devel"
LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://package.xml;beginline=12;endline=12;md5=d566ef916e9dedc494f5f793a6690ba5"

ROS_CN = "rplidar_ros2"
ROS_BPN = "rplidar_ros2"

ROS_BUILD_DEPENDS = " \
    rclcpp \
    rclcpp-components \
    sensor-msgs \
    std-srvs \
"

ROS_BUILDTOOL_DEPENDS = " \
    ament-cmake-auto-native \
    ament-cmake-ros-native \
"

ROS_EXPORT_DEPENDS = ""

ROS_BUILDTOOL_EXPORT_DEPENDS = ""

ROS_EXEC_DEPENDS = " \
    rclcpp \
    rclcpp-components \
    sensor-msgs \
    std-srvs \
"

# Currently informational only -- see http://www.ros.org/reps/rep-0149.html#dependency-tags.
ROS_TEST_DEPENDS = ""

DEPENDS = "${ROS_BUILD_DEPENDS} ${ROS_BUILDTOOL_DEPENDS}"
# Bitbake doesn't support the "export" concept, so build them as if we needed them to build this package (even though we actually
# don't) so that they're guaranteed to have been staged should this package appear in another's DEPENDS.
DEPENDS += "${ROS_EXPORT_DEPENDS} ${ROS_BUILDTOOL_EXPORT_DEPENDS}"

RDEPENDS:${PN} += "${@bb.utils.contains('DISTRO_FEATURES', 'meta-ros2', "${ROS_EXEC_DEPENDS}", "", d)}"

ROS_BRANCH ?= "branch=ros2-devel"
SRC_URI = "git://github.com/Slamtec/rplidar_ros;${ROS_BRANCH};protocol=https"
SRCREV = "61b66940490edfd42411ad67fe99c30dcf0e2efb"
S = "${WORKDIR}/git"

ROS_BUILD_TYPE = "ament_cmake"

inherit ros_${ROS_BUILD_TYPE}

FILES:${PN}:prepend = "${@bb.utils.contains('DISTRO_FEATURES', 'meta-ros2', "", "${datadir}/rplidar_ros", d)}"
FILES:${PN} += "${@bb.utils.contains('DISTRO_FEATURES', 'meta-ros2', "", "${libdir}/*", d)}"

do_package_qa[noexec] = "${@bb.utils.contains('DISTRO_FEATURES', 'meta-ros2', "0", "1", d)}"
PACKAGEFUNCS:remove = "${@bb.utils.contains('DISTRO_FEATURES', 'meta-ros2', "", "read_shlibdeps", d)}"