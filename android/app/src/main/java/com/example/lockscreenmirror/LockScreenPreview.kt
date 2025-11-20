package com.example.lockscreenmirror

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun LockScreenPreview(
    onDismiss: () -> Unit
) {
    var showCameraMirror by remember { mutableStateOf(false) }
    var buttonPressed by remember { mutableStateOf(false) }
    var currentTime by remember { mutableStateOf(getCurrentTime()) }
    
    // Update time every minute
    LaunchedEffect(Unit) {
        while (true) {
            delay(60000) // 1 minute
            currentTime = getCurrentTime()
        }
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF1a1a2e),
                        Color(0xFF16213e),
                        Color(0xFF0f3460),
                        Color(0xFF1a1a2e)
                    )
                )
            )
            .pointerInput(Unit) {
                detectTapGestures { onDismiss() }
            }
    ) {
        // Background pattern
        Canvas(
            modifier = Modifier.fillMaxSize()
        ) {
            drawBackgroundPattern()
        }
        
        // Status bar
        StatusBar(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        )
        
        // Main content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(80.dp))
            
            // Time display
            Text(
                text = currentTime.split(" ")[0], // Time part
                fontSize = 72.sp,
                fontWeight = FontWeight.Light,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            
            Text(
                text = currentTime.split(" ").drop(1).joinToString(" "), // Date part
                fontSize = 18.sp,
                color = Color.White.copy(alpha = 0.8f),
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(48.dp))
            
            // Notification previews
            NotificationPreviews()
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Camera mirror (when activated)
            AnimatedVisibility(
                visible = showCameraMirror,
                enter = fadeIn(animationSpec = tween(300)) + scaleIn(
                    initialScale = 0.8f,
                    animationSpec = tween(300)
                ),
                exit = fadeOut(animationSpec = tween(200)) + scaleOut(
                    targetScale = 0.8f,
                    animationSpec = tween(200)
                )
            ) {
                CameraMirrorPreview()
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Bottom controls
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Quick controls
                QuickControlButton(
                    icon = Icons.Default.Lightbulb,
                    contentDescription = "Flashlight"
                )
                
                // Camera shortcut button (iPhone style)
                val scale by animateFloatAsState(
                    targetValue = if (buttonPressed) 0.9f else 1f,
                    animationSpec = tween(100)
                )
                
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .scale(scale)
                        .background(
                            Color.White.copy(alpha = 0.3f),
                            CircleShape
                        )
                        .pointerInput(Unit) {
                            detectTapGestures(
                                onPress = {
                                    buttonPressed = true
                                    showCameraMirror = true
                                    tryAwaitRelease()
                                    buttonPressed = false
                                    showCameraMirror = false
                                }
                            )
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = "Camera Mirror",
                        modifier = Modifier.size(28.dp),
                        tint = Color.White
                    )
                }
                
                QuickControlButton(
                    icon = Icons.Default.ControlCamera,
                    contentDescription = "Control Center"
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
        }
        
        // Close button
        IconButton(
            onClick = onDismiss,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .statusBarsPadding()
                .padding(16.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Close",
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
fun StatusBar(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Carrier and signal
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Carrier",
                color = Color.White,
                fontSize = 14.sp
            )
            // Signal bars
            repeat(4) { index ->
                Box(
                    modifier = Modifier
                        .width(3.dp)
                        .height((6 + index * 2).dp)
                        .background(
                            Color.White.copy(alpha = if (index < 3) 1f else 0.3f),
                            RoundedCornerShape(1.dp)
                        )
                )
            }
        }
        
        // Battery and status
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Bluetooth,
                contentDescription = "Bluetooth",
                modifier = Modifier.size(16.dp),
                tint = Color.White.copy(alpha = 0.8f)
            )
            Text(
                text = "89%",
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
            Icon(
                imageVector = Icons.Default.BatterySaver,
                contentDescription = "Battery",
                modifier = Modifier.size(20.dp),
                tint = Color.White
            )
        }
    }
}

@Composable
fun NotificationPreviews() {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        NotificationCard(
            appName = "Messages",
            content = "Hey! How's the lock screen app going?",
            time = "2m ago"
        )
        NotificationCard(
            appName = "Camera",
            content = "Ready to capture your best moments",
            time = "Just now"
        )
    }
}

@Composable
fun NotificationCard(
    appName: String,
    content: String,
    time: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.1f)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(Color(0xFF4a90e2), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = appName.first().toString(),
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = appName,
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = time,
                        color = Color.White.copy(alpha = 0.6f),
                        fontSize = 12.sp
                    )
                }
                Text(
                    text = content,
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 13.sp,
                    maxLines = 2
                )
            }
        }
    }
}

@Composable
fun CameraMirrorPreview() {
    Box(
        modifier = Modifier
            .size(200.dp)
            .background(
                Brush.radialGradient(
                    colors = listOf(
                        Color(0xFF4a90e2).copy(alpha = 0.3f),
                        Color(0xFF2c3e50).copy(alpha = 0.6f)
                    )
                ),
                CircleShape
            )
            .clip(CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Default.CameraAlt,
                contentDescription = "Camera Preview",
                modifier = Modifier.size(48.dp),
                tint = Color.White.copy(alpha = 0.8f)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Camera Mirror",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun QuickControlButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String
) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .background(
                Color.White.copy(alpha = 0.2f),
                CircleShape
            )
            .pointerInput(Unit) {
                detectTapGestures { }
            },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            modifier = Modifier.size(24.dp),
            tint = Color.White.copy(alpha = 0.8f)
        )
    }
}

fun DrawScope.drawBackgroundPattern() {
    val gridSize = 50.dp.toPx()
    val dotRadius = 1.dp.toPx()
    
    for (x in 0..size.width.toInt() step gridSize.toInt()) {
        for (y in 0..size.height.toInt() step gridSize.toInt()) {
            drawCircle(
                color = Color.White.copy(alpha = 0.05f),
                radius = dotRadius,
                center = Offset(x.toFloat(), y.toFloat())
            )
        }
    }
}

fun getCurrentTime(): String {
    val calendar = Calendar.getInstance()
    val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
    val dateFormat = SimpleDateFormat("EEEE, MMMM d", Locale.getDefault())
    
    return "${timeFormat.format(calendar.time)} ${dateFormat.format(calendar.time)}"
}