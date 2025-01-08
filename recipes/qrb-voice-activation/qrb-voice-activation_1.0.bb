inherit pkgconfig cmake robotics-package
PV = "1.0"
PR = "0"

DESCRIPTION = "QRB voice activation libs"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/robotics/robotics-capacity:"
SRC_URI  = "file://qrb_voice_activation"
S = "${WORKDIR}/qrb_voice_activation"

DEPENDS = " \
    pa-pal-voiceui \
"

EXTRA_OECMAKE += "-DSYSROOT_INCDIR=${STAGING_INCDIR}"