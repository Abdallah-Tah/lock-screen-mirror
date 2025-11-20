package com.example.lockscreenmirror

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class QuickLaunchActivity : ComponentActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Check permissions and launch lock screen mirror directly
        when {
            !hasCameraPermission() -> {
                requestCameraPermission()
            }
            !hasOverlayPermission() -> {
                requestOverlayPermission()
            }
            else -> {
                startLockScreenService()
                finish()
            }
        }
    }
    
    private fun hasCameraPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            this, Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED
    }
    
    private fun hasOverlayPermission(): Boolean {
        return Settings.canDrawOverlays(this)
    }
    
    private fun requestCameraPermission() {
        ActivityCompat.requestPermissions(
            this, arrayOf(Manifest.permission.CAMERA), CAMERA_PERMISSION_CODE
        )
    }
    
    private fun requestOverlayPermission() {
        val intent = Intent(
            Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
            Uri.parse("package:$packageName")
        )
        startActivityForResult(intent, OVERLAY_PERMISSION_CODE)
    }
    
    private fun startLockScreenService() {
        val intent = Intent(this, LockScreenOverlayService::class.java)
        startForegroundService(intent)
    }
    
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        
        if (requestCode == CAMERA_PERMISSION_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                if (hasOverlayPermission()) {
                    startLockScreenService()
                    finish()
                } else {
                    requestOverlayPermission()
                }
            } else {
                // Open main activity to handle permissions properly
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }
    }
    
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        
        if (requestCode == OVERLAY_PERMISSION_CODE) {
            if (hasOverlayPermission() && hasCameraPermission()) {
                startLockScreenService()
                finish()
            } else {
                // Open main activity to handle permissions properly
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }
    }
    
    companion object {
        private const val CAMERA_PERMISSION_CODE = 1001
        private const val OVERLAY_PERMISSION_CODE = 1002
    }
}