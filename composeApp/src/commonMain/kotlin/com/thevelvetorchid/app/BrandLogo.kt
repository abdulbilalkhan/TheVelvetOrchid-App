package com.thevelvetorchid.app

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val LogoOrchid = Color(0xFF6D334D)
private val LogoRose = Color(0xFFD99BAF)
private val LogoGold = Color(0xFFC5A46D)

@Composable
fun VelvetOrchidBrandLogo(modifier: Modifier = Modifier) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically) {
        Canvas(Modifier.size(48.dp)) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            drawCircle(LogoGold, radius = size.minDimension * .47f, style = Stroke(width = 1.6.dp.toPx()))
            for (angle in listOf(-90f, -18f, 54f, 126f, 198f)) {
                rotate(angle, pivot = androidx.compose.ui.geometry.Offset(cx, cy)) {
                    drawOval(
                        color = LogoRose,
                        topLeft = androidx.compose.ui.geometry.Offset(cx - size.width * .13f, cy - size.height * .39f),
                        size = androidx.compose.ui.geometry.Size(size.width * .26f, size.height * .39f)
                    )
                }
            }
            drawCircle(LogoOrchid, radius = size.minDimension * .12f)
            drawCircle(LogoGold, radius = size.minDimension * .055f)
        }
        Spacer(Modifier.width(10.dp))
        Column {
            Text("THE VELVET ORCHID", color = LogoOrchid, fontSize = 14.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.1.sp)
            Text("C L I N I C", color = LogoGold, fontSize = 9.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 2.2.sp)
        }
    }
}
