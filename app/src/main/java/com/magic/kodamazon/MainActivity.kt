package com.magic.kodamazon

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.FrameLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {
    private lateinit var previewView: PreviewView
    private lateinit var overlay: MagicOverlayView
    private val requestCamera = 41
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        val root = FrameLayout(this)
        previewView = PreviewView(this).apply { scaleType = PreviewView.ScaleType.FILL_CENTER; implementationMode = PreviewView.ImplementationMode.COMPATIBLE }
        root.addView(previewView, FrameLayout.LayoutParams(-1, -1))
        overlay = MagicOverlayView(this)
        root.addView(overlay, FrameLayout.LayoutParams(-1, -1))
        overlay.setOnTouchListener { _, event -> if (event.action == android.view.MotionEvent.ACTION_DOWN) { overlay.setTarget(event.x, event.y); true } else false }
        val title = TextView(this).apply { text = "KOD AMAZON  •  TRYB POKAZU"; setTextColor(0xFFFFFFFF.toInt()); textSize = 12f; gravity = Gravity.CENTER; setPadding(16, 18, 16, 18) }
        root.addView(title, FrameLayout.LayoutParams(-1, -2, Gravity.TOP))
        val start = Button(this).apply { text = "START"; setOnClickListener { overlay.startShow() } }
        val controls = FrameLayout.LayoutParams(-1, -2, Gravity.BOTTOM).apply { setMargins(28, 16, 28, 28) }
        root.addView(start, controls)
        setContentView(root)
        if (hasCameraPermission()) startCamera() else ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.CAMERA), requestCamera)
    }
    private fun hasCameraPermission() = ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
    private fun startCamera() {
        val future = ProcessCameraProvider.getInstance(this)
        future.addListener({ val provider = future.get(); val preview = Preview.Builder().build().also { it.surfaceProvider = previewView.surfaceProvider }; provider.unbindAll(); provider.bindToLifecycle(this, CameraSelector.DEFAULT_BACK_CAMERA, preview) }, ContextCompat.getMainExecutor(this))
    }
    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == requestCamera && grantResults.firstOrNull() == PackageManager.PERMISSION_GRANTED) startCamera() else finish()
    }
}
