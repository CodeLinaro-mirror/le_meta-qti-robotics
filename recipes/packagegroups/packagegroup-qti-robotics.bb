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

    files_dir = os.path.join(d.getVar('DEPLOY_DIR'), 'oss_files')
    if not os.path.exists(files_dir):
        bb.utils.mkdirhier(files_dir)
    scripts = os.path.join(d.getVar('THISDIR'), 'files', '*')
    copy_cmd = "cp -r {} {}/".format(scripts, files_dir)
    subprocess.call(copy_cmd, shell=True)
}

do_package[prefuncs] += '${@bb.utils.contains("WITHIN_EXT_SDK", "1", "do_copy_files_to_artifact", "", d)}'
