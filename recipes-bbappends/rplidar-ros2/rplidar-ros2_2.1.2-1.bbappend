FILESEXTRAPATHS:prepend := "${THISDIR}/${BPN}:"

SRC_URI += "file://0001-Add-rplidar-scan-latency.patch"
FILES:${PN}:prepend = "${@bb.utils.contains('BASEMACHINE', 'qcm6490', "${datadir}/rplidar_ros", "", d)}"
FILES:${PN} += "${@bb.utils.contains('BASEMACHINE', 'qcm6490', "${libdir}/*", "", d)}"
