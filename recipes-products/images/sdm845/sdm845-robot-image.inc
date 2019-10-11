# Data open source Packages
IMAGE_INSTALL += "lib32-camera-server"
IMAGE_INSTALL += "lib32-camera-bridge"
IMAGE_INSTALL += "${@bb.utils.contains('DISTRO_FEATURES', 'ros', 'lib32-path-planning', '', d)}"
