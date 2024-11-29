inherit ros_distro_humble
inherit ros_superflore_generated

DESCRIPTION = "LLM Genie ROS2 package"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/BSD-3-Clause-Clear;md5=7a434440b651f4a472ca93716d01033a"

ROS_BUILD_DEPENDS = " \
    rclcpp \
    ament-cmake \
    ament-cmake-native \
    std-msgs \
    qrb-ros-llm-genie-interface \
"

ROS_BUILDTOOL_DEPENDS = " \
    ament-cmake-auto-native \
    ament-cmake-ros-native \
    rosidl-default-generators-native \
"

ROS_EXEC_DEPENDS = " \
    rclcpp \
    ament-cmake \
    std-msgs \
"

NON_ROS_EXEC_DEPENDS = " \
    qti-qnn \
"


TARGET_LDFLAGS  += " \
    -L${STAGING_LIBDIR}/../../qti-qnn/lib/aarch64-oe-linux-gcc11.2 \
"

DEPENDS = "${ROS_BUILD_DEPENDS} ${ROS_BUILDTOOL_DEPENDS} qti-qnn"

RDEPENDS:${PN} += "${ROS_EXEC_DEPENDS} ${NON_ROS_EXEC_DEPENDS}"

FILESPATH =+ "${WORKSPACE}/robotics/robotics-service/llm-genie:"
SRC_URI = "file://qrb-ros-llm-genie"
S = "${WORKDIR}/qrb-ros-llm-genie"

ROS_BUILD_TYPE = "ament_cmake"

inherit ros_${ROS_BUILD_TYPE} robotics-package
