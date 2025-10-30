cmake_minimum_required(VERSION 3.10.2)
project("opencvprocessor")

# Adjust OpenCV_DIR if needed. This expects the OpenCV Android SDK to be placed at:
# <project-root>/OpenCV-android-sdk/sdk/native/jni
set(OpenCV_DIR "${CMAKE_SOURCE_DIR}/../OpenCV-android-sdk/sdk/native/jni")

if(EXISTS "${OpenCV_DIR}/OpenCVConfig.cmake")
    message(STATUS "Found OpenCV at ${OpenCV_DIR}")
    find_package(OpenCV REQUIRED)
    include_directories(${OpenCV_INCLUDE_DIRS})
else()
    message(WARNING "OpenCV not found at ${OpenCV_DIR}. Please replace the placeholder OpenCV-android-sdk folder with the real OpenCV Android SDK.")
endif()

add_library(native-lib SHARED
        ../jni/native_lib.cpp
        ../jni/image_processor.cpp)

if(TARGET opencv_java4)
    target_link_libraries(native-lib
            opencv_java4
            android
            log)
else()
    target_link_libraries(native-lib
            ${OpenCV_LIBS}
            android
            log)
endif()
