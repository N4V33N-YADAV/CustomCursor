package com.customcursor.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.customcursor.app.model.CursorConfig
import com.customcursor.app.model.CursorShape
import kotlin.math.*

@Composable
fun CursorPreviewCanvas(config: CursorConfig, modifier: Modifier = Modifier) {
    var cursorPosition by remember { mutableStateOf<Offset?>(null) }
    Box(
        modifier = modifier
            .height(180.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(24.dp))
    ) {
        Canvas(
            Modifier.fillMaxSize().pointerInput(Unit) {
                awaitPointerEventScope {
                    while (true) {
                        val event = awaitPointerEvent()
                        if (event.type == PointerEventType.Move) {
                            event.changes.firstOrNull()?.let { cursorPosition = it.position }
                        }
                    }
                }
            }
        ) {
            val s = config.sizeDp.dp.toPx()
            val pos = cursorPosition ?: Offset(size.width / 2f, size.height / 2f)
            val fill = Color(config.fillColorArgb).copy(alpha = config.opacity)
            val borderColor = Color(config.borderColorArgb)
            val stroke = Stroke(config.borderThicknessDp * density, cap = StrokeCap.Round, join = StrokeJoin.Round)
            val cx = pos.x
            val cy = pos.y
            when (config.shape) {
                CursorShape.ARROW -> {
                    val p = Path().apply {
                        moveTo(cx, cy); lineTo(cx, cy + s * .75f)
                        lineTo(cx + s * .28f, cy + s * .55f)
                        lineTo(cx + s * .44f, cy + s * .92f)
                        lineTo(cx + s * .56f, cy + s * .88f)
                        lineTo(cx + s * .4f, cy + s * .5f)
                        lineTo(cx + s * .62f, cy + s * .5f); close()
                    }
                    drawPath(p, fill); drawPath(p, borderColor, style = stroke)
                }
                CursorShape.CIRCLE -> {
                    drawCircle(fill, s / 2, Offset(cx + s / 2, cy + s / 2))
                    drawCircle(borderColor, s / 2, Offset(cx + s / 2, cy + s / 2), style = stroke)
                }
                CursorShape.CROSSHAIR -> {
                    val g = s * .15f
                    drawLine(fill, Offset(cx - s / 2, cy), Offset(cx - g, cy), stroke.width)
                    drawLine(fill, Offset(cx + g, cy), Offset(cx + s / 2, cy), stroke.width)
                    drawLine(fill, Offset(cx, cy - s / 2), Offset(cx, cy - g), stroke.width)
                    drawLine(fill, Offset(cx, cy + g), Offset(cx, cy + s / 2), stroke.width)
                    drawCircle(borderColor, g, Offset(cx, cy), style = stroke)
                }
                CursorShape.DIAMOND -> {
                    val p = Path().apply {
                        moveTo(cx + s / 2, cy); lineTo(cx + s, cy + s / 2)
                        lineTo(cx + s / 2, cy + s); lineTo(cx, cy + s / 2); close()
                    }
                    drawPath(p, fill); drawPath(p, borderColor, style = stroke)
                }
                CursorShape.STAR -> {
                    val p = Path()
                    for (i in 0 until 10) {
                        val a = Math.PI / 5 * i - Math.PI / 2
                        val r = if (i % 2 == 0) s / 2 else s / 2 * .4f
                        val x = cx + s / 2 + r * cos(a).toFloat()
                        val y = cy + s / 2 + r * sin(a).toFloat()
                        if (i == 0) p.moveTo(x, y) else p.lineTo(x, y)
                    }
                    p.close(); drawPath(p, fill); drawPath(p, borderColor, style = stroke)
                }
                CursorShape.HAND -> {
                    val p = Path().apply {
                        moveTo(cx + s * .3f, cy + s * .4f)
                        lineTo(cx + s * .3f, cy + s * .85f)
                        lineTo(cx + s * .7f, cy + s * .85f)
                        lineTo(cx + s * .7f, cy + s * .25f)
                        lineTo(cx + s * .62f, cy + s * .25f)
                        lineTo(cx + s * .62f, cy + s * .15f)
                        lineTo(cx + s * .52f, cy + s * .15f)
                        lineTo(cx + s * .52f, cy + s * .1f)
                        lineTo(cx + s * .42f, cy + s * .1f)
                        lineTo(cx + s * .42f, cy + s * .15f)
                        lineTo(cx + s * .38f, cy + s * .15f)
                        lineTo(cx + s * .38f, cy + s * .25f)
                        lineTo(cx + s * .3f, cy + s * .25f); close()
                    }
                    drawPath(p, fill); drawPath(p, borderColor, style = stroke)
                }
            }
        }
    }
}
