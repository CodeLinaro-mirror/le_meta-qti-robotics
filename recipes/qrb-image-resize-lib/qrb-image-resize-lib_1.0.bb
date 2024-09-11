inherit pkgconfig cmake
inherit robotics-package
PV = "1.0"
PR = "0"

DESCRIPTION = "The library to resize acceleration base on EVA"
LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

# local file part
FILESPATH =+ "${WORKSPACE}/robotics/robotics-capacity:"
SRC_URI = "file://qrb_image_resize_lib"
S = "${WORKDIR}/qrb_image_resize_lib"

# build time dependency
DEPENDS = " \
    libdmabufheap \
    libvmmem \
    eva-noship \
    lib-mem-dmabuf \
"

# run time dependency
EXEC_DEPENDS = " \
    libdmabufheap \
    libvmmem \
    eva-noship \
    lib-mem-dmabuf \
"

RDEPENDS:${PN} += "${EXEC_DEPENDS}"
