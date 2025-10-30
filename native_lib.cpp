#include <jni.h>
#include <opencv2/opencv.hpp>
#include "image_processor.h"
#include <android/log.h>

#define LOG_TAG "native-lib"
#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, LOG_TAG, __VA_ARGS__)

extern "C" {

JNIEXPORT void JNICALL
Java_com_example_opencvprocessor_NativeLib_processFrame(JNIEnv* env, jobject /*thiz*/,
                                                        jbyteArray input, jint width, jint height) {
    jbyte* data = env->GetByteArrayElements(input, nullptr);
    if (data == nullptr) {
        LOGI("input data null");
        return;
    }
    // assume RGBA byte array
    cv::Mat rgba(height, width, CV_8UC4, (unsigned char*)data);
    ImageProcessor::applyEdgeDetection(rgba);
    env->ReleaseByteArrayElements(input, data, 0);
}
}
