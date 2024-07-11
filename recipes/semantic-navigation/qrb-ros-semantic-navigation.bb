inherit ros_distro_humble
inherit ros_component

DESCRIPTION      = "The semantic navigation package"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/BSD-3-Clause-Clear;md5=7a434440b651f4a472ca93716d01033a"

ROS_BUILD_DEPENDS = " \
    rclcpp \
    nav-msgs \
    tf2 \
    tf2-ros \
    tf2-geometry-msgs \
    qrb-ros-semantic-navigation-service-msgs \
    qrb-ros-map-service-interface \
    opencv \
    adreno \
    eva-noship \
    fastcv-noship \
"

ROS_BUILDTOOL_DEPENDS = " \
    ament-cmake-auto-native \
    ament-cmake-ros-native \
"

ROS_EXEC_DEPENDS = " \
    rclcpp \
    nav-msgs \
    tf2 \
    tf2-ros \
    tf2-geometry-msgs \
    qrb-ros-semantic-navigation-service-msgs \
    qrb-ros-map-service-interface \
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

FILESPATH =+ "${WORKSPACE}/robotics:"
SRC_URI = "file://robotics-service/semantic-navigation/qrb_ros_semantic_navigation"
S = "${WORKDIR}/robotics-service/semantic-navigation/qrb_ros_semantic_navigation"

ROS_BUILD_TYPE = "ament_cmake"

inherit ros_${ROS_BUILD_TYPE} robotics-package
