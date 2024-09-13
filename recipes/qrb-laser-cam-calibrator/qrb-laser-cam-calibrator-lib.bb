inherit pkgconfig cmake
inherit robotics-package
PV = "1.0"
PR = "0"

DESCRIPTION = "The library of 2dlidar camera extrinsic calibrator"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/robotics/robot-tools:"
SRC_URI  = "file://qrb_laser_cam_calibrator_lib"
S = "${WORKDIR}/qrb_laser_cam_calibrator_lib/"

DEPENDS += "pcl opencv libeigen ceres-solver glog"
