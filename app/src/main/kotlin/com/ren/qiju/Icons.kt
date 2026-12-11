package com.ren.qiju

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

/** 起居五枚导航图标：今天(太阳)、时间(沙漏)、吃喝(碗)、采买(购物袋)、我的(人)。 */
private fun stroke(color: Color) = Stroke(width = 1.8f, cap = StrokeCap.Round, join = StrokeJoin.Round)

@Composable
fun IconSun(color: Color) {
    Canvas(Modifier.size(22.dp)) {
        val s = size.width / 24f
        drawCircle(color, 4f*s, Offset(12f*s,12f*s), style = stroke(color))
        for (i in 0 until 8) {
            val a = i * Math.PI.toFloat() / 4
            drawLine(color,
                Offset(12f*s + kotlin.math.cos(a)*6.4f*s, 12f*s + kotlin.math.sin(a)*6.4f*s),
                Offset(12f*s + kotlin.math.cos(a)*9f*s, 12f*s + kotlin.math.sin(a)*9f*s),
                1.8f, StrokeCap.Round)
        }
    }
}

@Composable
fun IconHourglass(color: Color) {
    Canvas(Modifier.size(22.dp)) {
        val s = size.width / 24f
        drawPath(Path().apply {
            moveTo(6.5f*s,3.5f*s); lineTo(17.5f*s,3.5f*s)
            lineTo(13.7f*s,12f*s); lineTo(17.5f*s,20.5f*s)
            lineTo(6.5f*s,20.5f*s); lineTo(10.3f*s,12f*s); close()
        }, color, style = stroke(color))
        drawLine(color, Offset(9.5f*s,17.5f*s), Offset(14.5f*s,17.5f*s), 1.8f, StrokeCap.Round)
    }
}

@Composable
fun IconBowl(color: Color) {
    Canvas(Modifier.size(22.dp)) {
        val s = size.width / 24f
        drawPath(Path().apply {
            moveTo(4f*s,12.5f*s); lineTo(20f*s,12.5f*s)
            arcTo(androidx.compose.ui.geometry.Rect(4f*s,7f*s,20f*s,20f*s), 0f, 180f, false)
        }, color, style = stroke(color))
        drawPath(Path().apply {
            moveTo(8.5f*s,8.8f*s); quadraticBezierTo(8.5f*s,7.2f*s,10f*s,5.5f*s)
            moveTo(13.5f*s,8.8f*s); quadraticBezierTo(13.5f*s,7.2f*s,15f*s,5.5f*s)
        }, color, style = stroke(color))
    }
}

@Composable
fun IconBag(color: Color) {
    Canvas(Modifier.size(22.dp)) {
        val s = size.width / 24f
        drawPath(Path().apply {
            moveTo(5f*s,9.5f*s); lineTo(19f*s,9.5f*s)
            lineTo(17.4f*s,18.5f*s); quadraticBezierTo(17.2f*s,20f*s,15.4f*s,20f*s)
            lineTo(8.6f*s,20f*s); quadraticBezierTo(6.8f*s,20f*s,6.6f*s,18.5f*s); close()
        }, color, style = stroke(color))
        drawPath(Path().apply {
            moveTo(8.5f*s,9.5f*s); lineTo(12f*s,4f*s); lineTo(15.5f*s,9.5f*s)
        }, color, style = stroke(color))
    }
}

@Composable
fun IconPerson(color: Color) {
    Canvas(Modifier.size(22.dp)) {
        val s = size.width / 24f
        drawCircle(color, 3.6f*s, Offset(12f*s,8f*s), style = stroke(color))
        drawPath(Path().apply {
            moveTo(5f*s,20f*s)
            cubicTo(6.2f*s,16.6f*s,8.8f*s,15f*s,12f*s,15f*s)
            cubicTo(15.2f*s,15f*s,17.8f*s,16.6f*s,19f*s,20f*s)
        }, color, style = stroke(color))
    }
}
