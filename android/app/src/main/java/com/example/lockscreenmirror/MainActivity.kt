package com.example.lockscreenmirror

import android.Manifest
import android.content.Intent
import android.content.pm.ShortcutInfo
import android.content.pm.ShortcutManager
import android.graphics.drawable.Icon
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.lockscreenmirror.ui.theme.LockScreenMirrorTheme
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberPermissionState

class MainActivity : ComponentActivity() {
    
    private val overlayPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (Settings.canDrawOverlays(this)) {
            startLockScreenService()
        }
    }

    @OptIn(ExperimentalPermissionsApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LockScreenMirrorTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val cameraPermissionState = rememberPermissionState(
                        Manifest.permission.CAMERA
                    )
                    
                    MainScreen(
                        cameraPermissionState = cameraPermissionState,
                        onStartLockScreen = { requestPermissionsAndStart() },
                        onCreateShortcut = { createLockScreenShortcut() }
                    )
                }
            }
        }
    }
    
    private fun requestPermissionsAndStart() {
        // Check overlay permission
        if (!Settings.canDrawOverlays(this)) {
            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:$packageName")
            )
            overlayPermissionLauncher.launch(intent)
        } else {
            startLockScreenService()
        }
    }
    
    private fun startLockScreenService() {
        val intent = Intent(this, LockScreenOverlayService::class.java)
        startForegroundService(intent)
    }
    
    private fun createLockScreenShortcut() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N_MR1) {
            createDynamicShortcut()
        } else {
            Toast.makeText(this, "Shortcuts not supported on this Android version", Toast.LENGTH_SHORT).show()
        }
    }
    
    @RequiresApi(Build.VERSION_CODES.N_MR1)
    private fun createDynamicShortcut() {
        val shortcutManager = getSystemService(ShortcutManager::class.java)
        
        if (shortcutManager?.isRequestPinShortcutSupported == true) {
            val shortcutInfo = ShortcutInfo.Builder(this, "lock_screen_mirror_shortcut")
                .setShortLabel("Lock Mirror")
                .setLongLabel("Lock Screen Mirror")
                .setIcon(Icon.createWithResource(this, android.R.drawable.ic_menu_camera))
                .setIntent(Intent().apply {
                    action = Intent.ACTION_MAIN
                    setClass(this@MainActivity, QuickLaunchActivity::class.java)
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                })
                .build()

            val callbackIntent = shortcutManager.createShortcutResultIntent(shortcutInfo)
            val successCallback = android.app.PendingIntent.getBroadcast(
                this, 0, callbackIntent, android.app.PendingIntent.FLAG_IMMUTABLE
            )

            shortcutManager.requestPinShortcut(shortcutInfo, successCallback.intentSender)
            Toast.makeText(this, "Lock Screen Mirror shortcut created!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Shortcut creation not supported", Toast.LENGTH_SHORT).show()
        }
    }
}