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
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-rplidar-ros2_2.1.2-1-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-realsense2-camera_4.51.1-1-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-realsense2-camera-msgs_4.51.1-1-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'qcm6490', 'qirf-nav2-bringup_1.1.5-1-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-qrb-ros-imu_1.0-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'sensor-client_1.0-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-libqrc-udriver_1.0-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-libqrc_1.0-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-qrb-robot-base-manager_1.0-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-qrb-ros-robot-base_1.0-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-qrb-ros-robot-base-msgs_1.0-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-qrb-ros-robot-base-keyboard_1.0-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-qrb-ros-robot-base-urdf_1.0-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-nuttx_1.0-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-mcb-flash_1.0-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-qrb-ros-camera_0.1-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-dmabuf-transport_1.0-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-lib-mem-dmabuf_1.0-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"
PKG_LISTS += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-qrb-ros-transport_1.0-r0_${ROBOTICS_ARCH}.${IMAGE_PKGTYPE}', "", d)}"

# Add the runtime dependence for qirf sdk
RDEPENDS:qirf-sdk = "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-librealsense2', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-rplidar-ros2', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-realsense2-camera', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-realsense2-camera-msgs', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'qcm6490', 'qirf-nav2-bringup', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-qrb-ros-imu', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'sensor-client', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'qcm6490', 'qirf-qrb-ros-battery', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-libqrc-udriver', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-libqrc', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-qrb-robot-base-manager', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-qrb-ros-robot-base', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-qrb-ros-robot-base-msgs', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-qrb-ros-robot-base-keyboard', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-qrb-ros-robot-base-urdf', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-nuttx', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-mcb-flash', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-qrb-ros-camera', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qirf-dmabuf-transport', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-lib-mem-dmabuf', "", d)}"
RDEPENDS:qirf-sdk += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qirf-qrb-ros-transport', "", d)}"

# Add the dependence for generate sdk
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'librealsense2:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'rplidar-ros2:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'realsense2-camera:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'realsense2-camera-msgs:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'qcm6490', 'nav2-bringup:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qrb-ros-imu:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'kalama', 'libqrc-udriver:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'kalama', 'libqrc:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qrb-robot-base-manager:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qrb-ros-robot-base:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qrb-ros-robot-base-msgs:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qrb-ros-robot-base-keyboard:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qrb-ros-robot-base-urdf:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'kalama', 'nuttx:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'kalama', 'mcb-flash:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'sensor-client:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'qrb-ros-camera:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'qcm6490 kalama', 'dmabuf-transport:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'kalama', 'lib-mem-dmabuf:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
do_generate_robotics_sdk[depends] += "${@bb.utils.contains_any('MACHINE', 'kalama', 'qrb-ros-transport:do_package_write_${IMAGE_PKGTYPE}', "", d)}"
