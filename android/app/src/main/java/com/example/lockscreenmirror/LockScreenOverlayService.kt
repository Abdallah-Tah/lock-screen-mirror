package com.example.lockscreenmirror

import android.app.*
import android.content.Context
import android.content.Intent
import android.graphics.PixelFormat
import android.hardware.camera2.*
import android.os.IBinder
import android.view.*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.core.app.NotificationCompat
import com.example.lockscreenmirror.ui.theme.LockScreenMirrorTheme

class LockScreenOverlayService : Service() {
    
    private var windowManager: WindowManager? = null
    private var overlayView: View? = null
    private val channelId = "lock_screen_mirror_channel"
    
    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
        windowManager = getSystemService(Context.WINDOW_SERVICE) as WindowManager
        createOverlayView()
    }
    
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForeground(1, createNotification())
        showOverlay()
        return START_STICKY
    }
    
    override fun onBind(intent: Intent?): IBinder? = null
    
    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            channelId,
            "Lock Screen Mirror Service",
            NotificationManager.IMPORTANCE_LOW
        ).apply {
            description = "Shows lock screen mirror overlay"
            setSound(null, null)
        }
        
        val notificationManager = getSystemService(NotificationManager::class.java)
        notificationManager.createNotificationChannel(channel)
    }
    
    private fun createNotification(): Notification {
        return NotificationCompat.Builder(this, channelId)
            .setContentTitle("Lock Screen Mirror Active")
            .setContentText("Touch screen to access camera mirror")
            .setSmallIcon(android.R.drawable.ic_menu_camera)
            .setOngoing(true)
            .addAction(
                NotificationCompat.Action.Builder(
                    android.R.drawable.ic_menu_close_clear_cancel,
                    "Stop",
                    PendingIntent.getService(
                        this,
                        0,
                        Intent(this, LockScreenOverlayService::class.java).apply {
                            action = "STOP_SERVICE"
                        },
                        PendingIntent.FLAG_IMMUTABLE
                    )
                ).build()
            )
            .build()
    }
    
    private fun createOverlayView() {
        overlayView = ComposeView(this).apply {
            setContent {
                LockScreenMirrorTheme {
                    var showCameraMirror by remember { mutableStateOf(false) }
                    
                    LockScreenOverlay(
                        modifier = Modifier.fillMaxSize(),
                        showCameraMirror = showCameraMirror,
                        onCameraToggle = { showCameraMirror = it },
                        onDismiss = { stopSelf() }
                    )
                }
            }
        }
    }
    
    private fun showOverlay() {
        val layoutParams = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
            WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL or
            WindowManager.LayoutParams.FLAG_WATCH_OUTSIDE_TOUCH,
            PixelFormat.TRANSLUCENT
        )
        
        overlayView?.let { view ->
            windowManager?.addView(view, layoutParams)
        }
    }
    
    override fun onDestroy() {
        super.onDestroy()
        overlayView?.let { view ->
            windowManager?.removeView(view)
        }
    }
}