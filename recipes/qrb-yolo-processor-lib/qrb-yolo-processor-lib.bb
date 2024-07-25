inherit pkgconfig cmake
inherit robotics-package
PV = "1.0"
PR = "0"

DESCRIPTION = "The capacity library to exectute pre/post process for YOLO"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/robotics/robotics-capacity:"
SRC_URI  = "file://qrb_yolo_processor_lib"
S = "${WORKDIR}/qrb_yolo_processor_lib"

DEPENDS += "yaml-cpp opencv"
