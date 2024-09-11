SUMMARY = "NLopt is a library for nonlinear local and global optimization"
HOMEPAGE = "https://github.com/stevengj/nlopt"
SECTION = "libs"

LICENSE = "LGPL-2.1-or-later & MIT"

LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302 \
		    file://${COREBASE}/meta/files/common-licenses/LGPL-2.1-or-later;md5=2a4f4fd2128ea2f65047ee63fbca9f68"

inherit cmake pkgconfig ccache
SRC_URI = "git://github.com/stevengj/nlopt.git;protocol=https;branch=master;tag=58995c25b4d918759a107bd52a457122343b9c6d"

S = "${WORKDIR}/git"

DEPENDS += "gtest-native"


inherit robotics-package
INSANE_SKIP:${PN} += "installed-vs-shipped"
