inherit ros_distro_humble
inherit ros_component

DESCRIPTION      = "The object manipulation service package"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/BSD-3-Clause-Clear;md5=7a434440b651f4a472ca93716d01033a"

ROS_BUILD_DEPENDS = " \
    rclcpp \ 
    tf2 \
    tf2-ros \
    sensor-msgs \
    geometry-msgs \
    std-msgs \
    cv-bridge \
    opencv \
    adreno \
    eva-noship \
    fastcv-noship \
    pcl-conversions \
    pcl-ros \
    moveit-ros-planning-interface \
    realman-interface \
    qrb-ros-manipulator-interface \
    yaml-cpp \
"

ROS_BUILDTOOL_DEPENDS = " \
    ament-cmake-auto-native \
    ament-cmake-ros-native \
"

ROS_EXEC_DEPENDS = " \
    rclcpp \ 
    tf2 \
    tf2-ros \
    sensor-msgs \
    geometry-msgs \
    std-msgs \
    cv-bridge \
    adreno \
    eva-noship \
    pcl-conversions \
    pcl-ros \
    fastcv-noship \
    moveit-ros-planning-interface \    
    realman-interface \
"

NON_ROS_EXEC_DEPENDS = " \
    opencv \
    adreno \
    eva-noship \
    fastcv-noship \
    rvsdk \
    yaml-cpp \
"

DEPENDS = "${ROS_BUILD_DEPENDS} ${ROS_BUILDTOOL_DEPENDS} rvsdk"

RDEPENDS:${PN} += "${ROS_EXEC_DEPENDS} ${NON_ROS_EXEC_DEPENDS} qrb-ros-manipulator-interface"

FILESPATH =+ "${WORKSPACE}/robotics:"
SRC_URI = "file://robotics-service/object-manipulation/qrb-object-manipulation-service"
S = "${WORKDIR}/robotics-service/object-manipulation/qrb-object-manipulation-service"

ROS_BUILD_TYPE = "ament_cmake"

inherit ros_${ROS_BUILD_TYPE} robotics-package


