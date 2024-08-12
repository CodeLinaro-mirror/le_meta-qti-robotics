inherit ros_distro_humble
inherit ros_component

DESCRIPTION = "QRB Navigation Library"

HOMEPAGE         = "http://support.cdmatech.com"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/robotics/robotics-service:"
SRC_URI   =  "file://qrb_navigation_manager"
S         =  "${WORKDIR}/qrb_navigation_manager/"

ROS_CN = "qrb_ros_navigation"
ROS_BPN = "qrb_navigation_manager"

ROS_BUILD_DEPENDS = " \
    rclcpp \
    std-msgs \
    rclcpp-components \
    nav-msgs \
    nav-2d-msgs \
    nav2-msgs \
    geometry-msgs \
    rclcpp-action \
    rcutils \
    tf2 \
    tf2-ros \
    tf2-geometry-msgs \
    rclcpp-lifecycle \
    nav2-costmap-2d \
    visualization-msgs \
    opencv \
    qrb-ros-amr-msgs \
    qrb-ros-navigation-msgs \
"

ROS_BUILDTOOL_DEPENDS = " \
    ament-cmake-auto-native \
"

ROS_EXEC_DEPENDS = " \
    rclcpp \
    std-msgs \
    rclcpp-components \
    nav-msgs \
    nav-2d-msgs \
    nav2-msgs \
    geometry-msgs \
    rclcpp-action \
    rcutils \
    tf2 \
    tf2-ros \
    tf2-geometry-msgs \
    rclcpp-lifecycle \
    nav2-costmap-2d \
    visualization-msgs \
"

ROS_EXPORT_DEPENDS = " \
    rclcpp \
    std-msgs \
    rclcpp-components \
    nav-msgs \
    nav-2d-msgs \
    nav2-msgs \
    geometry-msgs \
    rclcpp-action \
    rcutils \
    tf2 \
    tf2-ros \
    tf2-geometry-msgs \
    rclcpp-lifecycle \
    nav2-costmap-2d \
    visualization-msgs \
"

ROS_BUILDTOOL_EXPORT_DEPENDS = ""

NON_ROS_EXEC_DEPENDS = " \
    opencv \
    qrb-ros-amr-msgs \
    qrb-ros-navigation-msgs \
"

DEPENDS = "${ROS_BUILD_DEPENDS} ${ROS_BUILDTOOL_DEPENDS}"
DEPENDS += "${ROS_EXPORT_DEPENDS} ${ROS_BUILDTOOL_EXPORT_DEPENDS}"

RDEPENDS:${PN} += "${ROS_EXEC_DEPENDS} ${NON_ROS_EXEC_DEPENDS}"

ROS_BUILD_TYPE = "ament_cmake"

inherit ros_${ROS_BUILD_TYPE} robotics-package
