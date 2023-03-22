# License applies to this recipe code, not to the packages installed by this recipe

LICENSE = "BSD-3-clause-clear"

DEPENDS = "opkg-native"

# the information of function sdk package(s)
FILESPATH =+ "${TOPDIR}/function_sdk/qim_sdk:"

SRC_URI = "file://opkg.conf"
SRC_URI =+ "file://packages.zip"

PACKAGES = "${PN}"
FILES:${PN} = "/"

do_install() {
    rm -rf ${D}/*
    for ipk in `find ${WORKDIR}/ -name "*.ipk" ! -name "*dbg_*" ! -name "*doc_*"`
    do
        echo $ipk
        opkg install $ipk --volatile-cache -f ${WORKDIR}/opkg.conf -o ${D}/ --add-arch qrb5165_rb5 --add-arch aarch64  --add-arch all  --force-depends
    done

    cd ${D}/
    rm -rf ${INSTALL_BLACKLIST}
    cd -
}

do_fetch[cleandirs] = "${S}"
do_unpack[cleandirs] = ""
do_configure[noexec] = "1"
do_compile[noexec] = "1"
do_prepare_recipe_sysroot[noexec] = "1"
do_populate_lic[noexec] = "1"
do_package_qa[noexec] = "1"

INSTALL_BLACKLIST += "\
    ./usr/lib/libsqlite3.so.0 \
    ./usr/lib/libsqlite3.so.0.8.6 \
"
