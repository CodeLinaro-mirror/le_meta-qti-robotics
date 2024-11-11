inherit pkgconfig cmake
inherit robotics-package
PV = "1.0"
PR = "0"


DESCRIPTION = "The capacity library for robot arm service ros package to exectute arm service nodes"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/robotics/robotics-service:"
SRC_URI  = "file://qrb_robot_arm_manager"
S = "${WORKDIR}/qrb_robot_arm_manager"

DEPENDS += "pcl glog opencv"
