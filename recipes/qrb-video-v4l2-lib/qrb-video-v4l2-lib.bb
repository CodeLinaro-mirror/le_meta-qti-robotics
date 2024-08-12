inherit pkgconfig cmake robotics-package
PV = "0.1"
PR = "0"

DESCRIPTION = "QRB Video V4l2 Library"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/robotics:"
SRC_URI  = "file://robotics-capacity"
S = "${WORKDIR}/robotics-capacity/qrb_video_v4l2_lib"

DEPENDS = " \
    glog \
    gflags \
"

EXTRA_OECMAKE  += "${@bb.utils.contains('WITHIN_EXT_SDK', '1', \
    '-DKERNEL_INCDIR=${STAGING_DIR}/${MACHINE}/usr/include/linux-msm', \
    '-DKERNEL_INCDIR=${STAGING_KERNEL_BUILDDIR}', \
    d)}"

EXTRA_OECMAKE += "-DCMAKE_EXPORT_COMPILE_COMMANDS:BOOL=ON"
