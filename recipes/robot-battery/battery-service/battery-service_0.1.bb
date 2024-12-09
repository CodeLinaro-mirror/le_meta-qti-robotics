inherit pkgconfig qprebuilt autotools-brokensep systemd

DESCRIPTION = "battery service"
LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

DEPENDS += "dbus"

FILESPATH =+ "${WORKSPACE}/robotics/robotics-capacity/robot-battery:"
SRC_URI  = "file://battery-service/"
SRC_URI += "file://battery-service/battery.service"

S = "${WORKDIR}/battery-service"

FILES:${PN} += "${libdir}"

# adding user add packages
USERADD_PACKAGES = "${PN}"
USERADD_PARAM_${PN} = "-u 1234 -d /home/myuser -r -s /bin/false myuser"

# need to export these variables for python-config to work
FILES:${PN} += "/sbin/*"
FILES:${PN} += "${systemd_unitdir}/system/"
FILES:${PN} += "/etc/*"
FILES:${PN} += "${libdir}"

do_install:append() {
    install -d ${D}/${sysconfdir}/init.d
    install -m 0755 ${S}/battery_service -D ${D}/sbin/battery_service
    if ${@bb.utils.contains('DISTRO_FEATURES', 'systemd', 'true', 'false', d)}; then
        install -d ${D}${systemd_unitdir}/system/
        install -m 644 ${S}/battery-config-default.txt -D ${D}/${sysconfdir}/battery-config-default.txt
        install -m 666 ${S}/battery-config.txt -D ${D}/${sysconfdir}/battery-config.txt
        install -m 0644 ${S}/battery.service -D ${D}${systemd_unitdir}/system/battery.service
        install -d ${D}${systemd_unitdir}/system/multi-user.target.wants/
        ln -sf ${systemd_unitdir}/system/battery.service \
           ${D}${systemd_unitdir}/system/multi-user.target.wants/battery.service
    fi
    install -m 644 ${S}/battery-dbus.conf -D ${D}/etc/dbus-1/system.d/battery-dbus.conf
}
do_package_qa[noexec] = "1"
