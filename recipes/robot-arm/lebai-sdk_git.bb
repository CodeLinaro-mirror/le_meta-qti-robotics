SUMMARY = "SDK for Lebai robot arm"
HOMEPAGE = "https://github.com/lebai-robotics"
SECTION = "libs"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=89aea4e17d99a7cacdbeed46a0096b10"

inherit cmake pkgconfig ccache
SRC_URI = "git:///github.com/lebai-robotics/lebai-sdk.git;protocol=https;branch=master \
	   file://0001-Modify-cmake-version-to-fit-ubuntu20-build.patch \
"

S = "${WORKDIR}/git"

SRCREV = "${AUTOREV}"

OECMAKE_FIND_ROOT_PATH_MODE_PROGRAM_class-target:qrb5165-rb5 = "BOTH"

