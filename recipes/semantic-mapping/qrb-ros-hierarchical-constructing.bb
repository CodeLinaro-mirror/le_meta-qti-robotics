inherit ros_distro_humble
inherit ros_component
inherit logging

DESCRIPTION = "Semantic Mapping Hierarchical Constructing ROS2 package"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/BSD-3-Clause-Clear;md5=7a434440b651f4a472ca93716d01033a"

ROS_BUILD_DEPENDS = " \
    ament-cmake \
    rclcpp \
    rclcpp-components \
    qrb-ros-manipulator-interface \
    sensor-msgs \
    geometry-msgs \
    std-msgs \
    cv-bridge \
    tf2 \
    tf2-ros \
    tf2-sensor-msgs \
    visualization-msgs \
    qrb-ros-hierarchical-msgs \
    qrb-ros-map-service-interface \
    opencv \
    libeigen \
"

ROS_BUILDTOOL_DEPENDS = " \
    ament-cmake-auto-native \
    ament-cmake-ros-native \
    ament-cmake-native \
    rosidl-default-generators-native \
"

ROS_EXEC_DEPENDS = " \
    rclcpp \
    rclcpp-components \
    qrb-map-service-interface \
    ros2launch \
    qrb-ros-manipulator-interface \
    sensor_msgs \
    geometry_msgs \
    std-msgs \
    cv-bridge \
    tf2 \
    tf2-ros \
    tf2-sensor-msgs \
    visualization-msgs \
    qrb-ros-hierarchical-msgs \
"

NON_ROS_EXEC_DEPENDS = " \
    opencv \
    rvsdk \
"

DEPENDS = "${ROS_BUILD_DEPENDS} ${ROS_BUILDTOOL_DEPENDS} rvsdk"

RDEPENDS:${PN} += "${ROS_EXEC_DEPENDS} ${NON_ROS_EXEC_DEPENDS}"

FILESPATH =+ "${WORKSPACE}/robotics/robotics-service/semantic-mapping:"
SRC_URI = "file://qrb-ros-hierarchical-constructing/"
S = "${WORKDIR}/qrb-ros-hierarchical-constructing"

ROS_BUILD_TYPE = "ament_cmake"

inherit ros_${ROS_BUILD_TYPE} robotics-package
