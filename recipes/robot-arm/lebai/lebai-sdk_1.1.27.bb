SUMMARY = "SDK for Lebai robot arm"
HOMEPAGE = "https://github.com/lebai-robotics"
SECTION = "libs"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=89aea4e17d99a7cacdbeed46a0096b10"

inherit cmake pkgconfig ccache
SRC_URI = "git://github.com/lebai-robotics/lebai-sdk.git;protocol=https;branch=master;tag=f6ccc0fb139e74ec0d0a836efd3dbd0503acd855"
S = "${WORKDIR}/git"

DEPENDS += "gtest"

do_install[dirs] += "${B}/html"

INSANE_SKIP:${PN} += "installed-vs-shipped"
inherit robotics-package
