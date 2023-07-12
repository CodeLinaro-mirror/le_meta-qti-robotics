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
    ${@bb.utils.contains("DISTRO_FEATURES", "auto-explore", "auto-explore path-planning", "", d)} \
    qti-robot-amr-ctrl \
    qti-robot-keyboard \
    qti-robot-urdf \
'

RDEPENDS:packagegroup-qti-gst-ros2 = ' \
    ${@bb.utils.contains("COMBINED_FEATURES", "qti-gst-ros2", "gst-ros2sink gst-ros2node", "", d)} \
'
