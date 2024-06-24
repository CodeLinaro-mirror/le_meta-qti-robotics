# Copyright (c) 2024 Qualcomm Innovation Center, Inc. All rights reserved.
# SPDX-License-Identifier: BSD-3-Clause-Clear

pkg_dest ?= "/opt/qcom/qirf-sdk"

do_move_opt() {
    install -d ${D}/${pkg_dest}

    for item in ${D}/*; do
        if [ -d "$item" ] && [ "$item" != "${D}/opt" ]; then
            cp -r "$item" "${D}/${pkg_dest}"
        fi
    done
}
do_install[postfuncs] += "do_move_opt"

# define the qirf-${PN} package to replace ${PN}
# package all the file to qirf-${PN}
# add provide for qirf-${PN} , keep ${PN} as provider too
# add Rprovider qirf-${PN} , keep ${PN} as provider too
PACKAGES = "qirf-${PN}"
FILES:qirf-${PN} = "${pkg_dest}"
PROVIDES += "qirf-${PN}"
RPROVIDES:qirf-${PN} += "${PN}"

RDEPNDS:qirf-${PN} = "${@get_runtime_depends('${PN}',d)}"

ROS_EXEC_DEPENDS ?= " "
EXEC_DEPENDS ?= " "

RDEPENDS:qirf-${PN}:remove = "${@bb.utils.contains_any("UBUNTU_VERSION", "jammy focal bionic", '${ROS_EXEC_DEPENDS}', '', d)}"
do_package_qa[noexec] = "${@bb.utils.contains_any("UBUNTU_VERSION", "jammy focal bionic", "1", "0", d)}"
INSANE_SKIP:${PN} += "installed-vs-shipped"

# while enable ubuntu target compilation ,stop the shlibs
PACKAGEFUNCS:remove = "${@bb.utils.contains_any("UBUNTU_VERSION", "jammy focal bionic", "package_do_shlibs", " ", d)}"

def get_runtime_depends(PN,d):
    # Your code here
    return d.getVar('RDEPENDS:'+PN, True)
