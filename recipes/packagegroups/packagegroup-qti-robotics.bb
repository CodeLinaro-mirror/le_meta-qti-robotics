SUMMARY = "QTI Robotics opensource Package Group"

LICENSE = "BSD-3-Clause"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

# Disable nuttx in platform: qrbx210
Robotics_Feature = "${@bb.utils.contains("BASEMACHINE", "qrbx210", "", "nuttx", d)}"

PROVIDES = "${PACKAGES}"

PACKAGES = ' \
    packagegroup-qti-robotics \
    ${@bb.utils.contains("COMBINED_FEATURES", "qti-gst-ros2", "packagegroup-qti-gst-ros2", "", d)} \
'

RDEPENDS_packagegroup-qti-robotics = ' \
    ${@bb.utils.contains("COMBINED_FEATURES", "qti-gst-ros2", "packagegroup-qti-gst-ros2", "", d)} \
    ${@bb.utils.contains("DISTRO_FEATURES", "librealsense2", "librealsense2 librealsense2-tests", "", d)} \
    ${@bb.utils.contains("DISTRO_FEATURES", "imu-client", "sensors-client", "", d)} \
    ${@bb.utils.contains("DISTRO_FEATURES", "ros2", "imud imu-ros2node", "", d)} \
    ${@bb.utils.contains("DISTRO_FEATURES", "ros2", "packagegroup-ros-foxy", "", d)} \
    ${@bb.utils.contains("DISTRO_FEATURES", "vslam", "${Robotics_Feature}", "", d)} \
    ${@bb.utils.contains("DISTRO_FEATURES", "vslam", "vslam", "", d)} \
    ${@bb.utils.contains("MACHINE_FEATURES", "tdk-sensors", "tdk-chx01-get-data-app tdk-hvc4223f-scripts tdk-thermistor-app", "", d)} \
    ${@bb.utils.contains("DISTRO_FEATURES", "auto-explore", "auto-explore path-planning", "", d)} \
    ${@bb.utils.contains("DISTRO_FEATURES", "vslam", "mcb-flash", "", d)} \
    ${@bb.utils.contains("DISTRO_FEATURES", "auto-explore", "mcb-flash", "", d)} \
    ${@bb.utils.contains("DISTRO_FEATURES", "auto-explore", "${Robotics_Feature}", "", d)} \
    ${@bb.utils.contains("DISTRO_FEATURES", "auto-explore", "lebai-sdk", "", d)} \
    ${@bb.utils.contains("DISTRO_FEATURES", "vslam", "lebai-sdk", "", d)} \
    ${@bb.utils.contains("DISTRO_FEATURES", "vslam", "lebai-sdk-dev", "", d)} \
    ${@bb.utils.contains("DISTRO_FEATURES", "auto-explore", "lebai-sdk-dev", "", d)} \
'

RDEPENDS_packagegroup-qti-gst-ros2 = ' \
    ${@bb.utils.contains("COMBINED_FEATURES", "qti-gst-ros2", "gst-ros2sink gst-ros2node", "", d)} \
'
