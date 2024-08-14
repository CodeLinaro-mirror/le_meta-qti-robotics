LICENSE = "BSD-3-Clause"

PACKAGE_ARCH = "${MACHINE_ARCH}"

do_populate_artifacts[depends] +=  ' \
    librealsense2:do_package_write_ipk \
    path-planning:do_package_write_ipk \
    rplidar-ros2:do_package_write_ipk \
    ncnn:do_package_write_ipk \
    gst-ros2node:do_package_write_ipk \
    realsense2-camera-msgs:do_package_write_ipk \
    realsense2-camera:do_package_write_ipk \
    dmabuf-transport:do_package_write_ipk \
    qrb-ros-camera:do_package_write_ipk \
    libgpiod:do_package_write_ipk \
    libqrc-udriver:do_package_write_ipk \
    qti-robot-amr-ctrl:do_package_write_ipk \
    qti-robot-keyboard:do_package_write_ipk \
    qti-robot-urdf:do_package_write_ipk \
'

INCRIMANTAL_ARTIFACTS = "robotics_function_sdk"

python do_populate_artifacts(){
    import subprocess
    import shutil

    populate_artifacts_list = [ \
    'librealsense2-2.53_2.53.1-r0_aarch64.ipk', \
    'librealsense2-tests_2.53.1-r0_aarch64.ipk', \
    'path-planning_1.0-r0_aarch64.ipk', \
    'rplidar-ros2_2.1.2-1-r0_aarch64.ipk', \
    'rplidar-ros2-dev_2.1.2-1-r0_aarch64.ipk', \
    'ncnn_1.0-r0_aarch64.ipk', \
    'gst-ros2node_0.1-r0_aarch64.ipk', \
    'realsense2-camera-msgs_4.51.1-1-r0_aarch64.ipk', \
    'realsense2-camera-msgs-dev_4.51.1-1-r0_aarch64.ipk', \
    'realsense2-camera_4.51.1-1-r0_aarch64.ipk', \
    'realsense2-camera-dev_4.51.1-1-r0_aarch64.ipk', \
    'dmabuf-transport_1.0-r0_aarch64.ipk', \
    'dmabuf-transport-dev_1.0-r0_aarch64.ipk', \
    'qrb-ros-camera_0.1-r0_aarch64.ipk', \
    'qrb-ros-camera-dev_0.1-r0_aarch64.ipk', \
    'libgpiod2_1.6.3-r0_aarch64.ipk', \
    'libqrc-udriver_1.0-r0_aarch64.ipk', \
    'qti-robot-amr-ctrl_1.0.0-1-r0_aarch64.ipk', \
    'qti-robot-keyboard_1.0.0-1-r0_aarch64.ipk', \
    'qti-robot-urdf_1.0.0-1-r0_aarch64.ipk']

    tarball_file_oss = os.path.join(d.getVar('DEPLOY_DIR'), 'artifacts', 'robotics_function_sdk_oss.tar.gz')

    #copy artifacts packages to deploy
    for pkg in populate_artifacts_list:
        file_full_path = os.path.join(d.getVar('DEPLOY_DIR_IPK'), pkg.split('_')[2].split('.')[0], pkg)
        ipk_dir_oss = os.path.join(d.getVar('DEPLOY_DIR'), 'artifacts','packages_oss')
        bb.note("artifacts file %s ,check if it exit " % (file_full_path))
        if not os.path.exists(ipk_dir_oss):
            bb.utils.mkdirhier(ipk_dir_oss)
        if os.path.isfile(file_full_path):
            bb.utils.copyfile(file_full_path, os.path.join(ipk_dir_oss, pkg))

    #copy artifacts to artifacts-oss, tar all oss files
    artifacts_dir = os.path.join(d.getVar('DEPLOY_DIR'), 'artifacts')
    artifacts_dir_oss = os.path.join(d.getVar('DEPLOY_DIR'),'artifacts_oss')
    shutil.copytree(artifacts_dir, artifacts_dir_oss, True)
    bb.note("copy to artifacts_oss dir is %s" % artifacts_dir_oss)

    #remove all prop files
    remove_file_prop = os.path.join(d.getVar('DEPLOY_DIR'), 'artifacts_oss', 'packages_prop')
    remove_prop_tar = os.path.join(d.getVar('DEPLOY_DIR'), 'artifacts_oss', 'robotics_function_sdk_prop.tar.gz')
    if os.path.exists(remove_file_prop):
        oe.path.remove(remove_file_prop)
    if os.path.exists(remove_prop_tar):
        oe.path.remove(remove_prop_tar)
    Incrimantal_artifacts_oss ="robotics_function_sdk_oss"

    #excute tar -zcvf command
    cmd = ['tar', '-czf', tarball_file_oss, '-C', d.getVar('DEPLOY_DIR'), '--transform', 's/^artifacts_oss/{}/'.format(Incrimantal_artifacts_oss), 'artifacts_oss']
    ret = subprocess.call(cmd)
    if ret != 0:
        bb.error('Failed to run %s!' % cmd)

    #copy oss tarball files to artifacts
    bb.utils.movefile(tarball_file_oss, os.path.join(d.getVar('DEPLOY_DIR'),'artifacts', 'robotics_function_sdk_oss.tar.gz'))
    oe.path.remove(artifacts_dir_oss)
    populate_artifacts_dir=os.path.join(d.getVar('TOPDIR'), 'function_sdk','qirf_sdk')
    if not os.path.exists(populate_artifacts_dir):
        bb.utils.mkdirhier(populate_artifacts_dir)
        bb.note("populate_artifacts_dir is %s" % populate_artifacts_dir)
    copy_cmd = "cp {} {}/".format(tarball_file_oss, populate_artifacts_dir)
    subprocess.call(copy_cmd, shell=True)
}

python do_install() {
    import subprocess

    files_dir = os.path.join(d.getVar('DEPLOY_DIR'), 'prop_files')
    if not os.path.exists(files_dir):
        bb.utils.mkdirhier(files_dir)
    scripts = os.path.join(d.getVar('THISDIR'), 'files', '*')
    copy_cmd = "cp {} {}/".format(scripts, files_dir)
    subprocess.call(copy_cmd, shell=True)
}

SYSROOT_DIRS_IGNORE = ""
FILES:${PN} = "/"

do_fetch_extra[cleandirs] = "${S}"
do_unpack[cleandirs] = ""
do_configure[noexec] = "1"
do_compile[noexec] = "1"
do_prepare_recipe_sysroot[noexec] = "1"
do_populate_lic[noexec] = "1"
do_package_qa[noexec] = "1"

INSANE_SKIP:${PN} += "already-stripped"
INHIBIT_SYSROOT_STRIP = "1"
EXCLUDE_FROM_SHLIBS = "1"

addtask do_populate_artifacts  before do_package after do_intall

