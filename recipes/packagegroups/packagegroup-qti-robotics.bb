SUMMARY = "QTI Robotics opensource Package Group"

LICENSE = "BSD-3-Clause"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

PROVIDES = "${PACKAGES}"

PACKAGES = ' \
    packagegroup-qti-robotics \
    ${@bb.utils.contains("COMBINED_FEATURES", "qti-gst-ros2", "packagegroup-qti-gst-ros2", "", d)} \
'

RDEPENDS:packagegroup-qti-robotics = ' \
    ${@bb.utils.contains("COMBINED_FEATURES", "qti-gst-ros2", "packagegroup-qti-gst-ros2", "", d)} \
    ${@bb.utils.contains("DISTRO_FEATURES", "librealsense2", "librealsense2 librealsense2-tests", "", d)} \
    ${@bb.utils.contains("DISTRO_FEATURES", "vslam", "vslam", "", d)} \
    ${@bb.utils.contains("MACHINE_FEATURES", "tdk-sensors", "tdk-chx01-get-data-app tdk-hvc4223f-scripts tdk-thermistor-app", "", d)} \
    ${@bb.utils.contains("DISTRO_FEATURES", "auto-explore", "auto-explore path-planning", "", d)} \
'

RDEPENDS:packagegroup-qti-gst-ros2 = ' \
    ${@bb.utils.contains("COMBINED_FEATURES", "qti-gst-ros2", "gst-ros2sink gst-ros2node", "", d)} \
'
