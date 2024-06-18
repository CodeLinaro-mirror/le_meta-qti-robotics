#License applicable to the recipe file only,  not to the packages installed by this recipe.
LICENSE = "BSD-3-Clause-Clear"

inherit fsdk-base fsdk-package

# The name and version of qirf SDK artifact
SDK_PN = "qirf-sdk"
PV = "2.0.0"

# The path infos of qirf content
SETUP_PATH = "${FILE_DIRNAME}/files/qirf-setup.sh \
              ${FILE_DIRNAME}/files/*install.sh"

SRC_URI += "file://qirf-setup.sh"
FILES:${PN}  = "/opt/qcom/qirf-sdk/share/*"
S = "${WORKDIR}"

do_install(){
    install -d ${D}/opt/qcom//qirf-sdk/share/
    cp ${S}/qirf-setup.sh ${D}/opt/qcom/qirf-sdk/share/
}

# ROBOTICS_ARCH default with PACKAGE_ARCH, debain : aarch64 -> arm64
# IMAGE_PKGTYPE : debian : deb , yocto default : ipk
# Add the packages into qirf sdk
PKG_LISTS = "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-librealsense2_2.54.2-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS = "${@bb.utils.contains_any('MACHINE', 'qcm6490', 'qirf-libqrchal_1.0-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-rplidar-ros2_2.1.2-1-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-realsense2-camera_4.51.1-1-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-realsense2-camera-msgs_4.51.1-1-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'qcm6490', 'qirf-nav2-bringup_1.1.5-1-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'qcm6490', 'qirf-qrb-ros-imu_1.0-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'qcm6490', 'qirf-qrb-ros-camera_0.1-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"

# Add the runtime dependence for qirf sdk
RDEPENDS:qirf-sdk = "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-librealsense2', "", d)}"
RDEPENDS:qirf-sdk = "${@bb.utils.contains_any('MACHINE', 'qcm6490', 'qirf-libqrchal', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-rplidar-ros2', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-realsense2-camera', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-realsense2-camera-msgs', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'qcm6490', 'qirf-nav2-bringup', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'qcm6490', 'qirf-qrb-ros-imu', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'qcm6490', 'qirf-qrb-ros-camera', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'qcm6490', 'qirf-qrb-ros-battery', "", d)}"

# Add the dependence for generate sdk
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'librealsense2:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'qcm6490', 'libqrchal:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'rplidar-ros2:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'realsense2-camera:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'realsense2-camera-msgs:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'qcm6490', 'nav2-bringup:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'qcm6490', 'qrb-ros-imu:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'qcm6490', 'qrb-ros-camera:do_package_write_${IMAGE_PKGTYPE}', "", d)}"