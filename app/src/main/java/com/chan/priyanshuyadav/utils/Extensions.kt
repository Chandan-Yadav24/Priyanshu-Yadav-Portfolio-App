package com.chan.priyanshuyadav.utils

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.BlurEffect
import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.graphics.DrawScope
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

fun Modifier.glassEffect(
    cornerRadius: Dp = 20.dp,
    blurRadius: Float = 16f // in pixels, not dp
): Modifier {
    return this
        .clip(RoundedCornerShape(cornerRadius))
        .drawWithContent {
            // First, blur what's behind
            val paint = Paint()
            paint.asFrameworkPaint().maskFilter =
                android.graphics.BlurMaskFilter(blurRadius, android.graphics.BlurMaskFilter.Blur.NORMAL)

            drawRect(Color.Transparent, style = androidx.compose.ui.graphics.drawscope.Fill)
            drawContent() // then draw the actual content
        }
        .background(
            Brush.verticalGradient(
                colors = listOf(
                    Color.White.copy(alpha = 0.15f),
                    Color.White.copy(alpha = 0.05f)
                )
            )
        )
}
