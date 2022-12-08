SUMMARY = "QTI Robotics opensource Package Group"

LICENSE = "BSD-3-Clause"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

RDEPENDS_packagegroup-qti-robotics = ' \
    librealsense2 \
    path-planning \
    gst-ros2node \
'

python do_copy_files_to_artifact() {
    import subprocess

    artifacts_dir = os.path.join(d.getVar('DEPLOY_DIR'), 'artifacts')
    if not os.path.exists(artifacts_dir):
        bb.utils.mkdirhier(artifacts_dir)
    scripts = os.path.join(d.getVar('THISDIR'), 'files', '*')
    copy_cmd = "cp -r {} {}/".format(scripts, artifacts_dir)
    subprocess.call(copy_cmd, shell=True)
}

do_package[prefuncs] += '${@bb.utils.contains("WITHIN_EXT_SDK", "1", "do_copy_files_to_artifact", "", d)}'
