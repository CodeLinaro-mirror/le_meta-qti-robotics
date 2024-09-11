inherit pkgconfig cmake

DESCRIPTION = "QRB Inference Manager library"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/robotics/robotics-capacity:"
SRC_URI  = "file://qrb_inference_manager/"

S = "${WORKDIR}/qrb_inference_manager"

BUILD_DEPENDS = " \
    qti-qnn \
    tensorflow-lite \
"

RDEPENDS:${PN} += " \
    tensorflow-lite \
"

DEPENDS = "${BUILD_DEPENDS}"

EXTRA_OECMAKE  += " \
    -DSYSROOT_INCDIR=${RECIPE_SYSROOT}/usr/include \
    -DQNN_SDK=${RECIPE_SYSROOT}/qti-qnn \
"

# just for work around QA check
ROS_EXEC_DEPENDS = "rclcpp"

#Disable the split of debug information into -dbg files
INHIBIT_PACKAGE_DEBUG_SPLIT = "1"

FILES:${PN} += "${libdir}"
FILES:${PN} += "${includedir}"

INSANE_SKIP:${PN} += "already-stripped"
INSANE_SKIP:${PN} += "staticdev"
INSANE_SKIP:${PN} += "installed-vs-shipped"
INSANE_SKIP:${PN} += "dev-so"

inherit robotics-package
