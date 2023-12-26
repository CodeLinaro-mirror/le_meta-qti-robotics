inherit pkgconfig qprebuilt autotools-brokensep systemd

DESCRIPTION = "sensor service"
LICENSE          = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

DEPENDS += "glib-2.0 property-vault"
DEPENDS += "qmi-framework"
DEPENDS += "protobuf"
DEPENDS += "protobuf-native"
DEPENDS += "sensors-ship-qti"
DEPENDS += "jsoncpp"
DEPENDS += "libbsd"
RDEPENDS:${PN} += "jsoncpp"

FILESPATH =+ "${WORKSPACE}/robotics/robot-sensor:"
SRC_URI  = "file://sensor-service/"
SRC_URI += "file://sensor-service/sensor-service.sh"
SRC_URI += "file://sensor-service/sensor-service.service"

S = "${WORKDIR}/sensor-service"


EXTRA_OECONF += " --enable-sns-direct-channel"

#Disable the split of debug information into -dbg files
INHIBIT_PACKAGE_DEBUG_SPLIT = "1"

#Skips check for .so symlinks
INSANE_SKIP:${PN} = "dev-so"

# need to export these variables for python-config to work
FILES:${PN} += "${includedir}/*"
FILES:${PN} += "/usr/lib/*"
FILES:${PN} += "/usr/bin/*"
FILES:${PN}-dev  = "${libdir}/*.la ${includedir}"
FILES:${PN} += "${sysconfdir}/sensors/*"
FILES:${PN} += "${systemd_unitdir}/system/"
FILES:${PN} += "/systemd/system/*"
RM_WORK_EXCLUDE += "${PN}"
SOLIBS = ".so"
FILES_SOLIBSDEV = ""

PACKAGE_ARCH    ?= "${MACHINE_ARCH}"

do_install:append() {
    install -d ${D}/${sysconfdir}/init.d
    install -m 0755 ${S}/sensor_service -D ${D}/sbin/sensor_service
    if ${@bb.utils.contains('DISTRO_FEATURES', 'systemd', 'true', 'false', d)}; then
        install -m 755 ${S}/sensor-service.sh -D ${D}/${sysconfdir}/sensor-service.sh
        install -d ${D}${systemd_unitdir}/system/
        install -m 644 ${S}/sensors_info_conf.default -D ${D}/${sysconfdir}/sensors_info_conf.default
        install -m 666 ${S}/sensors_info.conf -D ${D}/${sysconfdir}/sensors_info.conf
        install -m 0644 ${S}/sensor-service.service -D ${D}${systemd_unitdir}/system/sensor-service.service
        install -d ${D}${systemd_unitdir}/system/multi-user.target.wants/
        ln -sf ${systemd_unitdir}/system/sensor-service.service \
           ${D}${systemd_unitdir}/system/multi-user.target.wants/sensor-service.service
    else
        install -m 755 ${S}/sensor-service.sh -D ${D}/${sysconfdir}/init.d/sensor-service.sh
    fi
}
do_package_qa[noexec] = "1"
