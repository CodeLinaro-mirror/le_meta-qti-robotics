inherit cmake pkgconfig python3native

SUMMARY  = "QTI open-source ROS2 node based on Gstreamer"
LICENSE  = "BSD"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=3775480a712fc46a69647678acb234cb"

TARGET_SYS = "aarch64-linux-gnu"

APPEND_FLAGS += "-target ${TARGET_SYS} -I ${STAGING_INCDIR}/c++ "
OECMAKE_C_FLAGS:append   = "${APPEND_FLAGS}"
OECMAKE_CXX_FLAGS:append = "${APPEND_FLAGS}"

DEPENDS += "virtual/kernel"
DEPENDS += "system-core-headers"
DEPENDS += "llvm-arm-toolchain-native"
DEPENDS += "glib-2.0"
DEPENDS += "gstreamer1.0"
DEPENDS += "python3-pyparsing"
DEPENDS += "liblog"

DEPENDS += " \
    ament-cmake-native \
    ament-cmake \
    rclcpp \
    rcutils \
    rcpputils \
    poco \
    rmw \
    rmw-implementation \
    rcl \
    rcl-interfaces \
    rcl-logging-noop \
    rcl-logging-spdlog \
    gstreamer1.0-plugins-base \
    sensor-msgs \
    nav-msgs \
    geometry-msgs \
    cv-bridge \
    rosidl-adapter \
    rosidl-runtime-c \
    rosidl-typesupport-introspection-c \
    rosidl-typesupport-cpp \
    rosidl-typesupport-c \
    message-filters \
    ament-index-cpp \
    class-loader \
    rosidl-generator-c \
    console-bridge-vendor \
    image-transport \
    ament-package \
    libtinyxml2-6a \
"

RDEPENDS:${PN} += ""
INSANE_SKIP_${PN} += "dev-deps"

FILESPATH =+ "${TOPDIR}/workspace/src/vendor/qcom/opensource/robotics-oss:"
SRC_URI   =  "file://gst-ros2node/"
S         =  "${WORKDIR}/gst-ros2node/"

ROS_DIR    := "/opt/ros/qti/foxy"
INSTALL_LIBDIR := "${ROS_DIR}/lib"
EXTRA_OECMAKE  += "-DROS_DIR=${RECIPE_SYSROOT}/${ROS_DIR}"

EXTRA_OECMAKE  += "-DKERNEL_INCDIR=${STAGING_KERNEL_BUILDDIR}"
EXTRA_OECMAKE  += "-DGST_VERSION_REQUIRED=1.14.4"
EXTRA_OECMAKE  += "-DSYSROOT_INCDIR=${STAGING_INCDIR}"
EXTRA_OECMAKE  += "-DSYSROOT_LIBDIR=${STAGING_LIBDIR}"
EXTRA_OECMAKE  += "-DINSTALL_LIBDIR=${INSTALL_LIBDIR}"
EXTRA_OECMAKE  += "-DPLATFORM:STRING=linux"
EXTRA_OECMAKE  += "-DCPU:STRING=64"
EXTRA_OECMAKE  += "-DENABLE_LIBLOG:BOOL=True"
EXTRA_OECMAKE  += "-DCMAKE_CROSSCOMPILING:BOOL=True"
EXTRA_OECMAKE  += "-DCMAKE_C_COMPILER:STRING=${OECMAKE_C_COMPILER}"
EXTRA_OECMAKE  += "-DGNU:BOOL=True"

EXTRA_OECMAKE  += "-DROS_NATIVE_DIR=${RECIPE_SYSROOT}/${ROS_DIR}"

export PYTHONPATH = "${RECIPE_SYSROOT}${PYTHON_SITEPACKAGES_DIR}:${RECIPE_SYSROOT}/${ROS_DIR}/lib/python3.8/site-packages"

#do_configure[depends] += "virtual/kernel:do_shared_workdir"
do_configure:prepend() {
    echo "PYTHONPATH=${PYTHONPATH}"
    #use softlink to set tinyxml to version 2-6
    ln -sf ${STAGING_LIBDIR}/aarch64-linux-gnu/libtinyxml2.so.6 ${STAGING_LIBDIR}/libtinyxml2.so
}

do_install:append() {
    install -d ${D}/data/misc/ros2/
    install -d ${D}/${INSTALL_LIBDIR}/

    if [ -d "${WORKDIR}/gst-ros2node/config/" ];then
        cp -rf ${WORKDIR}/gst-ros2node/config/*.xml ${D}/data/misc/ros2/
    fi

    if [ ${@bb.utils.contains("PRODUCT", "ubuntu", "1", "0", d)} == "1" ]; then
        if [ -d "${D}/usr/share/" ];then
            cp  -rf ${D}/usr/share/ ${D}/${ROS_DIR}/
            rm -rf ${D}/usr
        fi
    fi
}

FILES:${PN} += "\
    ${ROS_DIR}/* \
    /data/* "

SOLIBS = ".so*"
FILES_SOLIBSDEV = ""
do_package_qa[noexec] = "1"
PACKAGEFUNCS:remove = "${@bb.utils.contains('DISTRO_FEATURES', 'meta-ros2', "", "read_shlibdeps", d)}"
