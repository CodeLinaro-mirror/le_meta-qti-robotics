#!/bin/bash
#
#Copyright (c) 2023-2024 Qualcomm Innovation Center, Inc. All rights reserved.
#SPDX-License-Identifier: BSD-3-Clause-Clear
#

QIRF_SRC_DIR1="$(pwd)/../../../../../sources/robotics/robot-sensor"
QIRF_SRC_DIR2="$(pwd)/../../../../../sources/robotics/robot-camera"

# API check is disabled by default
qirf_package_list=()

qirf_test_list=" \
    qrb-ros-imu \
    qrb-ros-camera \
"
IFS=' ' read -r -a qirf_array <<< "$qirf_test_list"

ERROR(){
    local message="$1"
    echo -e "\e[91mError: $message\e[0m"
}

qirf_api_check() {
    # ros environment Host setup
    source /opt/ros/humble/setup.sh

    for dir in "${qirf_package_list[@]}"; do
        cd $dir || exit 1
        # BUILD_TESTS_ONLY=ON, build test case only
        colcon build --cmake-args -DBUILD_TESTS_ONLY=ON
        if [ $? -ne 0 ]; then
            echo "Error building test code in $dir. Exiting."
            exit 1
        fi
        colcon test --event-handler=console_direct+
        if [ $? -ne 0 ]; then
            echo "Error testing in $dir. Exiting."
            exit 1
        fi
        # clean the build cache
        rm -rf ./install ./log ./build && cd -
    done
}

start_sanity_check() {
    echo "Compile QIRF Test, and check APIs..."
    for package_xml in $(find $QIRF_SRC_DIR1 -name "package.xml"); do
        qirf_package_dir=$(dirname $package_xml)
        qirf_last_name=$(basename "$qirf_package_dir")
        if [[ " ${qirf_array[*]} " =~ " $qirf_last_name " ]]; then
            qirf_package_list+=("$qirf_package_dir")
        fi
    done

    for package_xml in $(find $QIRF_SRC_DIR2 -name "package.xml"); do
        qirf_package_dir=$(dirname $package_xml)
        qirf_last_name=$(basename "$qirf_package_dir")
        if [[ " ${qirf_array[*]} " =~ " $qirf_last_name " ]]; then
            qirf_package_list+=("$qirf_package_dir")
        fi
    done

    echo "API check list: ${qirf_package_list[@]}"

    # Test case just run in X86 to test api compatibility,
    # so it should be compiledin X86 environment
    # api_check just only compiles test case
    qirf_api_check
}

start_sanity_check
echo "Compile QIRF OSS Successfully!"
