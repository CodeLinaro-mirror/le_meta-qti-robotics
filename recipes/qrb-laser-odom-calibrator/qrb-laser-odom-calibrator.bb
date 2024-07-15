inherit ros_distro_humble
inherit ros_component

DESCRIPTION = "QRB Laser odometry calibrator"

HOMEPAGE         = "http://support.cdmatech.com"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/robotics/robot-tools:"
SRC_URI   =  "file://qrb_laser_odom_calibrator"
S         =  "${WORKDIR}//qrb_laser_odom_calibrator/src/qrb_laser_odom_calibrator/"

ROS_CN = "qrb_laser_odom_calibrator"
ROS_BPN = "qrb_laser_odom_calibrator"

ROS_BUILD_DEPENDS = " \
    rclcpp \
    std-msgs \
    rclcpp-components \
    nav-msgs \
    nav2-msgs \
    geometry-msgs \
    nav-2d-msgs \
    opencv \
    libeigen \
    pcl \
    pcl-conversions \
    rclcpp-lifecycle \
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
    nav-2d-msgs \
    rclcpp-lifecycle \
"
NON_ROS_EXEC_DEPENDS = " \
    libeigen \
    pcl \
    pcl-conversions \
    opencv \  
"
ROS_EXPORT_DEPENDS = " \
    rclcpp \
    std-msgs \
    rclcpp-components \
    nav-msgs \
    nav2-msgs \
    geometry-msgs \
    nav-2d-msgs \
    opencv \
    libeigen \
    pcl \
    pcl-conversions \
    rclcpp-lifecycle \
"

ROS_BUILDTOOL_EXPORT_DEPENDS = ""

DEPENDS = "${ROS_BUILD_DEPENDS} ${ROS_BUILDTOOL_DEPENDS}"
DEPENDS += "${ROS_EXPORT_DEPENDS} ${ROS_BUILDTOOL_EXPORT_DEPENDS}"
#DEPENDS +="libeigen opencv pcl pcl-conversions" 
RDEPENDS:${PN} = "${ROS_EXEC_DEPENDS} ${NON_ROS_EXEC_DEPENDS}"

ROS_BUILD_TYPE = "ament_cmake"
inherit ros_${ROS_BUILD_TYPE}

inherit robotics-package