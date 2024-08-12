inherit pkgconfig qprebuilt autotools-brokensep

DESCRIPTION = "sensor client"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

DEPENDS += "glib-2.0"
DEPENDS += "qmi-framework"
DEPENDS += "protobuf"
DEPENDS += "protobuf-native"
DEPENDS += "sensors-ship-qti"

FILESPATH =+ "${WORKSPACE}/robotics/robotics-capacity/robot-sensor:"
SRC_URI  = "file://sensor-client/"

S = "${WORKDIR}/sensor-client"

EXTRA_OECONF += " --enable-sns-direct-channel"

FILES:${PN} += "${includedir} ${FILES_SOLIBSDEV}"
PACKAGES = "${PN} ${PN}-dbg"
INSANE_SKIP:${PN} += "dev-so"

do_install:append() {
    install -d ${D}/usr/include/
    install -m 0755 ${S}/inc/*.h -D ${D}${includedir}
}