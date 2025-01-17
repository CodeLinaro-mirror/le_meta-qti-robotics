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
FUNCTION = " \
    qirf-librealsense2 \
    qirf-rplidar-ros2 \
    qirf-realsense2-camera \
    qirf-realsense2-camera-msgs \
    qirf-qrb-ros-imu \
    qirf-dmabuf-transport \
    qirf-qrb-ros-camera \
"

FUNCTION:append:kalama = " \
    qirf-qrb-ros-pms-interface \
    qirf-qrb-ros-pms-service \
    qirf-libqrc-udriver \
    qirf-libqrc \
    qirf-qrb-ros-manipulator \
    qirf-lebai-sdk \
    qirf-qrb-robot-base-manager \
    qirf-qrb-ros-robot-base \
    qirf-qrb-ros-robot-base-msgs \
    qirf-qrb-ros-robot-base-keyboard \
    qirf-qrb-ros-robot-base-urdf \
    qirf-qrb-laser-odom-calibrator \
    qirf-qrb-ros-slam-msgs \
    qirf-nuttx \
    qirf-realman-bringup \
    qirf-realman-desc \
    qirf-realman-interface \
    qirf-realman-control \
    qirf-realman-driver \
    qirf-realman-m2config-63 \
    qirf-nlopt \
    qirf-mcb-flash \
    qirf-lib-mem-dmabuf \
    qirf-qrb-ros-transport \
    qirf-qrb-image-resize-lib \
    qirf-qrb-ros-image-resize \
    qirf-qrb-colorspace-convert-lib \
    qirf-qrb-ros-colorspace-convert \
    qirf-qrb-yolo-processor-lib \
    qirf-qrb-ros-yolo-processor \
    qirf-qrb-ros-vision-msgs \
    qirf-qrb-ros-system-monitor \
    qirf-qrb-offline-jpeg-lib \
    qirf-qrb-ros-compressed-image-transport \
    qirf-cartographer \
    qirf-cartographer-ros-msgs \
    qirf-cartographer-ros \
    qirf-qrb-ros-amr-msgs \
    qirf-qrb-ros-amr \
    qirf-qrb-amr-manager \
    qirf-qrb-ros-navigation-msgs \
    qirf-qrb-ros-navigation \
    qirf-qrb-navigation-manager \
    qirf-qrb-inference-manager \
    qirf-qrb-ros-tensor-list-msgs \
    qirf-qrb-ros-nn-inference \
    qirf-qrb-ros-vision-service \
    qirf-qrb-ros-vision-service-msgs \
    qirf-qrb-vision-manager \
    qirf-qrb-audio-manager \
    qirf-qrb-ros-audio-service-msgs \
    qirf-qrb-ros-audio-service \
    qirf-qrb-audio-common-lib \
    qirf-qrb-ros-audio-common-msgs \
    qirf-qrb-ros-audio-common \
    qirf-qrb-video-v4l2-lib \
    qirf-qrb-ros-video \
    qirf-qrb-ros-sensor-service-interfaces \
    qirf-qrb-ros-sensor-service \
    qirf-inventory-scan-msgs \
    qirf-inventory-scan \
    qirf-qrb-ros-map-service-interface \
    qirf-qrb-ros-map-service \
    qirf-qrb-ros-manipulator-interface \
    qirf-qrb-ros-semantic-navigation-service-msgs \
    qirf-qrb-ros-semantic-navigation \
    qirf-qrb-ros-battery \
    qirf-orbbec-camera-msgs \
    qirf-orbbec-camera \
    qirf-ros2-benchmark-interfaces \
    qirf-ros2-benchmark \
    qirf-qrb-ros-benchmark \
    qirf-qrb-motion-manager \
    qirf-qrb-ros-motion-msgs \
    qirf-qrb-ros-motion-service \
    qirf-qrb-robot-arm-manager \
    qirf-qrb-ros-robot-arm-service \
    qirf-qrb-ros-robot-arm-service-msgs \
    qirf-qrb-ros-llm-genie \
    qirf-qrb-ros-llm-genie-interface \
    qirf-qrb-object-manipulation-service \
    qirf-qrb-laser-cam-calibrator-lib \
    qirf-qrb-ros-laser-cam-calibr \
    qirf-qrb-ros-voice-activation \
    qirf-qrb-ros-voice-activation-msgs \
    qirf-qrb-voice-activation \
    qirf-qrb-ros-hierarchical-constructing \
    qirf-qrb-ros-hierarchical-msgs \
    qirf-qrb-ros-semantic-mapping \
"

FCUNTION:append:qcm6490 = " \
    qirf-nav2-bringup \
    qirf-qrb-ros-battery \
"

RDEPENDS:qirf-sdk = "${FUNCTION}"
