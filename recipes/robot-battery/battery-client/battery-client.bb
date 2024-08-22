inherit pkgconfig qprebuilt autotools-brokensep robotics-package

DESCRIPTION = "battery client"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

DEPENDS += "dbus"

FILESPATH =+ "${WORKSPACE}/robotics/robotics-capacity/robot-battery:"
SRC_URI  = "file://battery-client/"

S = "${WORKDIR}/battery-client"

EXTRA_OECONF += " --with-sanitized-headers=${STAGING_KERNEL_BUILDDIR}/usr/include"
EXTRA_OECONF += " --with-glib"


do_install:append() {
    install -m 0755 ${S}/battery_client_test -D ${D}/sbin/battery_client_test
    install -d ${D}/usr/include/
    install -m 0755 ${S}/inc/*.hpp -D ${D}/usr/include
}

