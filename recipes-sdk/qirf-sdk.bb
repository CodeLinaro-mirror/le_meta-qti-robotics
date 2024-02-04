#License applicable to the recipe file only,  not to the packages installed by this recipe.
LICENSE = "BSD-3-Clause-Clear"

inherit fsdk-base fsdk-package

SRC_URI =+ "file://install.sh"
SRC_URI =+ "file://uninstall.sh"

# The path infos of qirf content
TOOLCHAIN_PATH = "${TOPDIR}/SDK"
SETUP_PATH = "${FILE_DIRNAME}/files/setup.sh"

PKG_LISTS = " \
  librealsense2-2.54_2.54.2-r0_armv8-2a.ipk \
  librealsense2-dev_2.54.2-r0_armv8-2a.ipk \
  librealsense2-tests_2.54.2-r0_armv8-2a.ipk \
  ${@bb.utils.contains('DISTRO_FEATURES', 'ros2-humble', \
  'rplidar-ros2_2.1.2-1-r0_armv8-2a.ipk \
  rplidar-ros2-dev_2.1.2-1-r0_armv8-2a.ipk \
  realsense2-camera-msgs_4.51.1-1-r0_armv8-2a.ipk \
  realsense2-camera-msgs-dev_4.51.1-1-r0_armv8-2a.ipk \
  realsense2-camera_4.51.1-1-r0_armv8-2a.ipk \
  realsense2-camera-dev_4.51.1-1-r0_armv8-2a.ipk \
  nav2-bringup_1.1.5-1-r0_armv8-2a.ipk \
  nav2-bringup-dev_1.1.5-1-r0_armv8-2a.ipk \
  auto-explore_1.0-r0_armv8-2a.ipk \
  follow-me_1.0-r0_armv8-2a.ipk \
  mono-vslam_1.0-r0_armv8-2a.ipk \
  depth-vslam_1.0-r0_armv8-2a.ipk \
  stereo-vslam_1.0-r0_armv8-2a.ipk \
  voxel-map_1.0-r0_armv8-2a.ipk \
  dfs_1.0-r0_armv8-2a.ipk \
  qrb-ros-imu_1.0-r0_armv8-2a.ipk \
  vio_1.0-r0_armv8-2a.ipk' \
  , '', d)} \
"

# The name and version of qirf SDK artifact
SDK_PN = "qirf-sdk"
PV = "2.0.0"
