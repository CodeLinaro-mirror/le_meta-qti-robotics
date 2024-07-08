inherit pkgconfig cmake
inherit robotics-package
PV = "1.0"
PR = "0"

DESCRIPTION = "The library to convert color space base on opengles"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/robotics/robotics-capacity:"
SRC_URI  = "file://qrb_colorspace_convert_lib/"
S = "${WORKDIR}/qrb_colorspace_convert_lib"

DEPENDS = " \
    virtual/egl \
    virtual/libgles2 \
"

EXTRA_OECMAKE:append = " -DBUILD_TESTING=ON"
