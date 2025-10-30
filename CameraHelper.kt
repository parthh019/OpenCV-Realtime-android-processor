package com.example.opencvprocessor

import android.annotation.SuppressLint
import android.app.Activity
import android.graphics.ImageFormat
import android.hardware.Camera

@SuppressLint("MissingPermission")
class CameraHelper(
    private val activity: Activity,
    private val onFrame: (ByteArray, Int, Int) -> Unit
) {
    private var camera: Camera? = null

    fun startCamera() {
        camera = Camera.open()
        val params = camera!!.parameters
        params.previewFormat = ImageFormat.NV21
        val size = params.previewSize
        camera!!.parameters = params

        camera!!.setPreviewCallback { data, cam ->
            val width = cam.parameters.previewSize.width
            val height = cam.parameters.previewSize.height
            val rgba = convertToRGBA(data, width, height)
            onFrame(rgba, width, height)
        }
        camera!!.startPreview()
    }

    fun stopCamera() {
        camera?.setPreviewCallback(null)
        camera?.release()
        camera = null
    }

    private fun convertToRGBA(nv21: ByteArray, width: Int, height: Int): ByteArray {
        val rgba = ByteArray(width * height * 4)
        var yIndex = 0
        var uvIndex = width * height
        for (j in 0 until height) {
            var u = 0
            var v = 0
            for (i in 0 until width) {
                val y = 0xff and nv21[yIndex++].toInt()
                if (j % 2 == 0 && i % 2 == 0) {
                    v = 0xff and nv21[uvIndex++].toInt()
                    u = 0xff and nv21[uvIndex++].toInt()
                }
                val r = (y + (1.370705 * (v - 128))).toInt()
                val g = (y - (0.698001 * (v - 128) + 0.337633 * (u - 128))).toInt()
                val b = (y + (1.732446 * (u - 128))).toInt()
                val idx = (j * width + i) * 4
                rgba[idx] = r.coerceIn(0, 255).toByte()
                rgba[idx + 1] = g.coerceIn(0, 255).toByte()
                rgba[idx + 2] = b.coerceIn(0, 255).toByte()
                rgba[idx + 3] = 255.toByte()
            }
        }
        return rgba
    }
}
