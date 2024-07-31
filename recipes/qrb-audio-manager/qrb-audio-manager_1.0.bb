inherit pkgconfig cmake
inherit robotics-package

DESCRIPTION = "QRB Audio Manager library"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/robotics/robotics-capacity:"
SRC_URI  = "file://qrb_audio_manager"
S = "${WORKDIR}/qrb_audio_manager"
