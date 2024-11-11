inherit ros_distro_humble
inherit ros_component

DESCRIPTION = "QRB Navigation ROS Interfaces"

HOMEPAGE         = "http://support.cdmatech.com"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/vendor/qcom/opensource/qrb-ros-service:"
SRC_URI   =  "file://qrb_ros_navigation"
S         =  "${WORKDIR}/qrb_ros_navigation/"

ROS_CN = "qrb_ros_navigation"
ROS_BPN = "qrb_ros_navigation"

ROS_BUILD_DEPENDS = " \
    rclcpp \
    std-msgs \
    rclcpp-components \
    nav-msgs \
    nav2-msgs \
    geometry-msgs \
    rclcpp-action \
    tf2 \
    nav-2d-msgs \
    tf2-ros \
    tf2-geometry-msgs \
    rclcpp-lifecycle \
    nav2-costmap-2d \
    visualization-msgs \
    opencv \
    qrb-ros-amr-msgs \
    qrb-ros-navigation-msgs \
    qrb-navigation-manager \
    qrb-ros-robot-base-msgs \
"

ROS_BUILDTOOL_DEPENDS = " \
    ament-cmake-auto-native \
"

ROS_EXEC_DEPENDS = " \
    rclcpp \
    std-msgs \
    rclcpp-components \
    nav-msgs \
    nav2-msgs \
    geometry-msgs \
    rclcpp-action \
    tf2 \
    nav-2d-msgs \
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
    nav2-msgs \
    geometry-msgs \
    rclcpp-action \
    tf2 \
    nav-2d-msgs \
    tf2-ros \
    tf2-geometry-msgs \
    rclcpp-lifecycle \
    nav2-costmap-2d \
    visualization-msgs \
"

NON_ROS_EXEC_DEPENDS = " \
    opencv \
    qrb-ros-amr-msgs \
    qrb-ros-navigation-msgs \
    qrb-navigation-manager \
    qrb-ros-robot-base-msgs \
"

ROS_BUILDTOOL_EXPORT_DEPENDS = ""

DEPENDS = "${ROS_BUILD_DEPENDS} ${ROS_BUILDTOOL_DEPENDS}"
DEPENDS += "${ROS_EXPORT_DEPENDS} ${ROS_BUILDTOOL_EXPORT_DEPENDS}"

RDEPENDS:${PN} += "${ROS_EXEC_DEPENDS} ${NON_ROS_EXEC_DEPENDS}"

ROS_BUILD_TYPE = "ament_cmake"

inherit ros_${ROS_BUILD_TYPE} robotics-package
