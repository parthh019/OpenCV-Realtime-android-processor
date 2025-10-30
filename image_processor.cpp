#include "image_processor.h"

void ImageProcessor::applyEdgeDetection(cv::Mat &rgba) {
    cv::Mat gray, edges;
    cv::cvtColor(rgba, gray, cv::COLOR_RGBA2GRAY);
    cv::Canny(gray, edges, 50, 150);
    cv::cvtColor(edges, rgba, cv::COLOR_GRAY2RGBA);
}
