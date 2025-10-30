package com.example.opencvprocessor

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.os.Bundle
import android.view.SurfaceHolder
import android.view.SurfaceView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private lateinit var cameraHelper: CameraHelper
    private lateinit var surfaceView: SurfaceView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        surfaceView = SurfaceView(this)
        setContentView(surfaceView)

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.CAMERA), 101)
        } else {
            startCamera()
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>,
                                            grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 101 && grantResults.isNotEmpty() &&
            grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            startCamera()
        }
    }

    private fun startCamera() {
        cameraHelper = CameraHelper(this) { frame, width, height ->
            // frame is RGBA byte array
            NativeLib.processFrame(frame, width, height)
            drawToSurface(frame, width, height)
        }
        surfaceView.holder.addCallback(object : SurfaceHolder.Callback {
            override fun surfaceCreated(holder: SurfaceHolder) {
                cameraHelper.startCamera()
            }

            override fun surfaceDestroyed(holder: SurfaceHolder) {
                cameraHelper.stopCamera()
            }

            override fun surfaceChanged(
                holder: SurfaceHolder?, format: Int, width: Int, height: Int
            ) {}
        })
    }

    private fun drawToSurface(frame: ByteArray, width: Int, height: Int) {
        val bmp = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        bmp.copyPixelsFromBuffer(java.nio.ByteBuffer.wrap(frame))
        val canvas = surfaceView.holder.lockCanvas()
        canvas?.drawBitmap(bmp, 0f, 0f, null)
        surfaceView.holder.unlockCanvasAndPost(canvas)
    }
}
