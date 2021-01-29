inherit cmake pkgconfig python3native

SUMMARY  = "QTI open-source ROS2 node based on Gstreamer"
iSECTION = "multimedia"
LICENSE  = "BSD"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=3775480a712fc46a69647678acb234cb"

def config_target_sys(d):
    if d.getVar('PRODUCT', True) == 'ubuntu':
        return "aarch64-linux-gnu"
    else:
        return "${TARGET_ARCH}${TARGET_VENDOR}${@['-' + d.getVar('TARGET_OS'), ''][d.getVar('TARGET_OS') == ('' or 'custom')]}"

TARGET_SYS = "${@config_target_sys(d)}"

APPEND_FLAGS += '${@bb.utils.contains("PRODUCT", "ubuntu", \
                "-target ${TARGET_SYS} -I ${STAGING_INCDIR}/c++ ", "", d)}'
OECMAKE_C_FLAGS_append   = "${APPEND_FLAGS}"
OECMAKE_CXX_FLAGS_append = "${APPEND_FLAGS}"

# Dependencies.
DEPENDS += "virtual/kernel"
DEPENDS += "system-core-headers"
DEPENDS += "llvm-arm-toolchain-native"
DEPENDS += "glib-2.0"
DEPENDS += "gstreamer1.0"
DEPENDS += "python3-pyparsing"
DEPENDS += "liblog"
DEPENDS += '${@bb.utils.contains("PRODUCT", "ubuntu", \
      "" ,\
      "gstreamer1.0-plugins-base  poco", d)}'

DEPENDS += '${@bb.utils.contains("PRODUCT", "ubuntu", "ros2-dashing", \
   "ament-cmake-native \
    rclcpp \
    sensor-msgs \
    geometry-msgs \
    rosidl-adapter \
    rcl-logging-noop \
    message-filters \
    ament-index-cpp \
    class-loader \
    rosidl-generator-c \
    console-bridge-vendor \
    image-transport", d)} \
'

FILESPATH =+ "${WORKSPACE}/vendor/qcom/opensource/robotics-oss:"
SRC_URI   =  "file://gst-ros2node/"
S         =  "${WORKDIR}/gst-ros2node/"

DASHING_DIR    := '${@bb.utils.contains("PRODUCT", "ubuntu", \
    "/opt/ros/dashing", "/usr/", d)}'
INSTALL_LIBDIR := '${@bb.utils.contains("PRODUCT", "ubuntu", \
    "/opt/ros/dashing/lib", "/usr/lib", d)}'

EXTRA_OECMAKE  += "-DKERNEL_INCDIR=${STAGING_KERNEL_BUILDDIR}"
EXTRA_OECMAKE  += "-DGST_VERSION_REQUIRED=1.14.4"
EXTRA_OECMAKE  += "-DSYSROOT_INCDIR=${STAGING_INCDIR}"
EXTRA_OECMAKE  += "-DSYSROOT_LIBDIR=${STAGING_LIBDIR}"
EXTRA_OECMAKE  += "-DDASHING_DIR=${RECIPE_SYSROOT}/${DASHING_DIR}"
EXTRA_OECMAKE  += "-DINSTALL_LIBDIR=${INSTALL_LIBDIR}"
EXTRA_OECMAKE  += "-DPLATFORM:STRING=linux"
EXTRA_OECMAKE  += "-DCPU:STRING=64"
EXTRA_OECMAKE  += "-DENABLE_LIBLOG:BOOL=True"
EXTRA_OECMAKE  += "-DCMAKE_CROSSCOMPILING:BOOL=True"
EXTRA_OECMAKE  += "-DCMAKE_C_COMPILER:STRING=${OECMAKE_C_COMPILER}"
EXTRA_OECMAKE  += '${@bb.utils.contains("PRODUCT", "ubuntu", \
                  "-DROS_FOXY:BOOL=False", "-DROS_FOXY:BOOL=True", d)}'
EXTRA_OECMAKE  += '${@bb.utils.contains("PRODUCT", "ubuntu", \
                  "-DGNU:BOOL=True", "-DGNU:BOOL=False", d)}'

EXTRA_OECMAKE  += '${@bb.utils.contains("PRODUCT", "ubuntu", \
    "-DDASHING_NATIVE_DIR=${RECIPE_SYSROOT}/${DASHING_DIR}", \
    "-DDASHING_NATIVE_DIR=${RECIPE_SYSROOT_NATIVE}/${DASHING_DIR}", d)}'

export PYTHONPATH = "${RECIPE_SYSROOT}${PYTHON_SITEPACKAGES_DIR}"

do_configure[depends] += "virtual/kernel:do_shared_workdir"
do_configure_prepend() {
    echo "PYTHONPATH=${PYTHONPATH}"
}

do_install_append() {
    install -d ${D}/data/misc/ros2/
    install -d ${D}/${INSTALL_LIBDIR}/

    if [ -d "${WORKDIR}/gst-ros2node/config/" ];then
        cp -rf ${WORKDIR}/gst-ros2node/config/*.xml ${D}/data/misc/ros2/
    fi

    if [ ${@bb.utils.contains("PRODUCT", "ubuntu", "1", "0", d)} == "1" ]; then
        if [ -d "${D}/usr/share/" ];then
            cp  -rf ${D}/usr/share/ ${D}/${DASHING_DIR}/
            rm -rf ${D}/usr
        fi
    fi
}

FILES_${PN} += "\
    ${DASHING_DIR}/* \
    /data/* "

SOLIBS = ".so*"
FILES_SOLIBSDEV = ""
do_package_qa[noexec] = "1"
#RM_WORK_EXCLUDE += "${PN}"
