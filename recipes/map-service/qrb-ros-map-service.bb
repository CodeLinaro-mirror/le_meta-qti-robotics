inherit ros_distro_humble
inherit ros_component
inherit logging

DESCRIPTION = "Semantic Map Service ROS2 package"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/BSD-3-Clause-Clear;md5=7a434440b651f4a472ca93716d01033a"

ROS_BUILD_DEPENDS = " \
    ament-cmake \
    rclcpp \
    rclcpp-components \
    qrb-ros-map-service-interface \
    opencv \
    adreno \
    eva-noship \
    fastcv-noship \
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
"

NON_ROS_EXEC_DEPENDS = " \
    opencv \
    adreno \
    eva-noship \
    fastcv-noship \
    rvsdk \
"

DEPENDS = "${ROS_BUILD_DEPENDS} ${ROS_BUILDTOOL_DEPENDS} rvsdk"

RDEPENDS:${PN} += "${ROS_EXEC_DEPENDS} ${NON_ROS_EXEC_DEPENDS}"

FILESPATH =+ "${WORKSPACE}/robotics/robotics-service/map-service:"
SRC_URI = "file://qrb-ros-map-service/"
S = "${WORKDIR}/qrb-ros-map-service"

ROS_BUILD_TYPE = "ament_cmake"

inherit ros_${ROS_BUILD_TYPE} robotics-package
