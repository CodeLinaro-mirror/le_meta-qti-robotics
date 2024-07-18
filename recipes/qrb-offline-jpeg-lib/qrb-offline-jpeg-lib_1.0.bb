inherit pkgconfig cmake
inherit robotics-package
PV = "1.0"
PR = "0"

DESCRIPTION = "qrb_offline_jpeg_lib provide wrappered qmmf-sdk interfaces for qrb_ros_compressed_image_transport"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/robotics/robotics-capacity:"
SRC_URI  = "file://qrb_offline_jpeg_lib/"
S = "${WORKDIR}/qrb-offline-jpeg-lib"

DEPENDS = " \
    qmmf-sdk \
    libdmabufheap \
"

