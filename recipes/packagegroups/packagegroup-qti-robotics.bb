SUMMARY = "QTI Robotics opensource Package Group"

LICENSE = "BSD-3-Clause"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

RDEPENDS:packagegroup-qti-robotics = '\
    path-planning \
    librealsense2 \
'
