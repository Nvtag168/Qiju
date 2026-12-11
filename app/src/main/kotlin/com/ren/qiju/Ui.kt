package com.ren.qiju

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** 器物 v11.27 公用件（起居版）：昼卡 + 夜卡 + 天穹。 */

@Composable
fun PaperCard(modifier: Modifier = Modifier, pad: Dp = 18.dp,
              content: @Composable ColumnScope.() -> Unit) {
    val shape = RoundedCornerShape(T.rCard)
    Column(modifier.fillMaxWidth()
        .shadow(7.dp, shape, clip = false,
            ambientColor = Color(0xFF3A2C1A).copy(alpha = .16f),
            spotColor = Color(0xFF3A2C1A).copy(alpha = .26f))
        .clip(shape).background(T.card).border(1.dp, T.cline, shape)
        // 起居的主卡在原稿里顶着一道 3dp 的灶火橙边（.hero{border-top:3px solid #C25E1E}）
        .drawBehind { drawRect(T.ac, size = androidx.compose.ui.geometry.Size(size.width, 3.dp.toPx())) }
        .drawWithContent {
            drawContent()
            val h = 1.dp.toPx()
            drawLine(Color.White.copy(alpha = .72f),
                Offset(0f, h / 2f), Offset(size.width, h / 2f), strokeWidth = h)
        }
        .padding(pad),
        content = content)
}

/** 夜卡：深蓝底，字用米白系。左上留一处 12% 的暖光，黑蓝不至于死。 */
@Composable
fun NightCard(modifier: Modifier = Modifier, pad: Dp = 20.dp,
              content: @Composable ColumnScope.() -> Unit) {
    val shape = RoundedCornerShape(T.rCard)
    Column(modifier.fillMaxWidth()
        .shadow(16.dp, shape, clip = false,
            ambientColor = Color(0xFF181210).copy(alpha = .5f),
            spotColor = Color(0xFF181210).copy(alpha = .7f))
        .clip(shape).background(T.night)
        .drawBehind {
            drawRect(Brush.radialGradient(
                colors = listOf(T.nightAcc.copy(alpha = .12f), Color.Transparent),
                center = Offset(size.width * .08f, 0f),
                radius = size.width * 1.15f))
        }
        .border(1.dp, T.nightLine, shape).padding(pad),
        content = content)
}

@Composable
fun BlockTitle(title: String, note: String = "", night: Boolean = false) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(7.dp).clip(RoundedCornerShape(4.dp))
            .background(if (night) T.nightAcc else T.ac))
        Spacer(Modifier.width(9.dp))
        Text(title, fontSize = Ty.h3, fontWeight = FontWeight.Bold, fontFamily = T.serif,
            color = if (night) T.nightInk else T.ink)
        if (note.isNotEmpty()) {
            Spacer(Modifier.width(9.dp))
            Text(note, fontSize = Ty.tiny, fontWeight = FontWeight.SemiBold,
                color = if (night) T.nightSub else T.mut)
        }
    }
}

@Composable
fun RowLine(left: String, right: String = "", last: Boolean = false, night: Boolean = false,
            sub: String = "", rightColor: Color = T.ink) {
    Column(Modifier.fillMaxWidth()) {
        Row(Modifier.fillMaxWidth().padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
            Column(Modifier.weight(1f)) {
                Text(left, fontSize = Ty.body, color = if (night) T.nightInk else T.ink2, lineHeight = 20.sp)
                if (sub.isNotEmpty()) {
                    Spacer(Modifier.height(2.dp))
                    Text(sub, fontSize = Ty.note, color = if (night) T.nightSub else T.faint)
                }
            }
            if (right.isNotEmpty()) {
                Spacer(Modifier.width(12.dp))
                Text(right, fontSize = Ty.body, fontWeight = FontWeight.SemiBold,
                    color = if (night) T.nightInk else rightColor)
            }
        }
        if (!last) Box(Modifier.fillMaxWidth().height(1.dp)
            .background(if (night) T.nightLine else T.rowLine))
    }
}

@Composable
fun PButton(text: String, enabled: Boolean = true, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(modifier.fillMaxWidth().height(48.dp).clip(RoundedCornerShape(T.rBtn))
        .background(if (enabled) T.ac else T.cline).pressClickable { if (enabled) onClick() },
        contentAlignment = Alignment.Center) {
        Text(text, fontSize = Ty.btn, fontWeight = FontWeight.Bold,
            color = if (enabled) Color.White else T.faint)
    }
}

@Composable
fun GhostButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(modifier.fillMaxWidth().height(48.dp).clip(RoundedCornerShape(T.rBtn))
        .background(T.tint).pressClickable { onClick() }, contentAlignment = Alignment.Center) {
        Text(text, fontSize = Ty.btn, fontWeight = FontWeight.Bold, color = T.ac)
    }
}

/** 夜卡里的按钮：陶土橙实心 */
@Composable
fun NightButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(modifier.fillMaxWidth().height(48.dp).clip(RoundedCornerShape(T.rBtn))
        .background(T.sun).pressClickable { onClick() }, contentAlignment = Alignment.Center) {
        Text(text, fontSize = Ty.btn, fontWeight = FontWeight.Bold, color = T.night)
    }
}

@Composable
fun Tag(text: String, accent: Boolean = false, night: Boolean = false, square: Boolean = false) {
    val shape = if (square) RoundedCornerShape(3.dp) else RoundedCornerShape(T.rChip)
    Box(Modifier.then(if (square) Modifier.border(1.dp,
        if (night) T.nightLine else T.cline, shape) else Modifier)
        .clip(shape)
        .background(when {
            accent && night -> T.nightAcc; accent -> T.ac; night -> Color(0x1AFFFFFF)
            else -> Color(0xFFF3E5CC)
        }).padding(horizontal = 10.dp, vertical = 4.dp)) {
        Text(text, fontSize = Ty.note, fontWeight = FontWeight.SemiBold,
            color = when {
                accent && night -> T.night; accent -> Color.White
                night -> T.nightInk; else -> T.ink2
            })
    }
}

@Composable
fun NameSeal(text: String, color: Color = T.ac) {
    Box(Modifier.size(56.dp).clip(RoundedCornerShape(5.dp)).background(color),
        contentAlignment = Alignment.Center) {
        Text(text, fontSize = 21.sp, fontWeight = FontWeight.Bold, fontFamily = T.serif,
            color = Color.White, textAlign = TextAlign.Center, lineHeight = 26.sp)
    }
}

@Composable
fun Prog(pct: Float, night: Boolean = false, modifier: Modifier = Modifier) {
    Box(modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp))
        .background(if (night) Color(0x33FFFFFF) else Color(0x14607A4A))) {
        Box(Modifier.fillMaxHeight().fillMaxWidth(pct.coerceIn(0f, 1f))
            .clip(RoundedCornerShape(4.dp))
            .background(if (night) T.nightAcc else T.ac))
    }
}

@Composable
fun Switch(on: Boolean, onToggle: () -> Unit) {
    Box(Modifier.width(46.dp).height(28.dp).clip(RoundedCornerShape(14.dp))
        .background(if (on) T.ac else Color(0xFFDAC6A8))
        .clickable(interactionSource = MutableInteractionSource(), indication = null) { onToggle() },
        contentAlignment = if (on) Alignment.CenterEnd else Alignment.CenterStart) {
        Box(Modifier.padding(horizontal = 3.dp).size(22.dp)
            .clip(RoundedCornerShape(11.dp)).background(Color.White))
    }
}

@Composable
fun PageTitle(title: String, sub: String, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxWidth()) {
        Text(title, fontSize = Ty.ptitle, fontWeight = FontWeight.Bold, fontFamily = T.serif, color = T.ink)
        Spacer(Modifier.height(5.dp))
        Text(sub, fontSize = Ty.bodyS, color = T.mut, lineHeight = 21.sp)
    }
}

/** 页头：标题 + 一句注 + 天穹（太阳/月亮当天里走） */
@Composable
fun DayHeader(title: String, sub: String, skyPhase: Int, gear: Boolean = false, onGear: () -> Unit = {}) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(title, fontSize = Ty.ptitle, fontWeight = FontWeight.Bold, fontFamily = T.serif, color = T.ink)
            Spacer(Modifier.height(5.dp))
            Text(sub, fontSize = Ty.bodyS, color = T.mut, lineHeight = 21.sp)
        }
        if (gear) GearButton(onGear)
        Spacer(Modifier.width(8.dp))
        Sky(skyPhase)
    }
}

/** 天穹：一道拱线，太阳按 phase 从升到落，夜里换成月亮 */
@Composable
fun Sky(phase: Int) {
    Canvas(Modifier.size(76.dp, 32.dp)) {
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(3f, h - 3f)
            quadraticBezierTo(w / 2, -h * 0.2f, w - 3f, h - 3f)
        }
        drawPath(path, T.mut.copy(0.42f), style = Stroke(1.2f))
        val t = (phase.coerceIn(0, 4)) / 4f
        val cx = 8f + (w - 16f) * t
        val cy = h - 6f - (h * 0.55f) * kotlin.math.sin(t * Math.PI.toFloat())
        if (phase >= 4) {
            drawCircle(T.sealText, 5f, Offset(cx, cy))
            drawCircle(T.paper, 4f, Offset(cx + 3f, cy - 2f))
        } else {
            drawCircle(T.sun.copy(0.18f), 10f, Offset(cx, cy))
            drawCircle(T.sun, 5f, Offset(cx, cy))
        }
    }
}

/** 大数字（起居的焦点） */
@Composable
fun BigFigure(text: String, unit: String = "", night: Boolean = false) {
    Row(verticalAlignment = Alignment.Bottom) {
        Text(text, fontSize = 46.sp, fontWeight = FontWeight.Bold, fontFamily = T.serif,
            color = if (night) T.nightInk else T.ink, lineHeight = 50.sp)
        if (unit.isNotEmpty()) {
            Spacer(Modifier.width(3.dp))
            Text(unit, fontSize = 18.sp, color = if (night) T.nightSub else T.mut)
        }
    }
}

@Composable
fun GearButton(onClick: () -> Unit) {
    Box(Modifier.size(38.dp).clip(RoundedCornerShape(12.dp)).background(T.card)
        .border(1.dp, T.cline, RoundedCornerShape(12.dp)).pressClickable { onClick() },
        contentAlignment = Alignment.Center) {
        GearIcon(T.ink2)
    }
}

@Composable
fun PaperField(value: String, onChange: (String) -> Unit, placeholder: String = "",
               modifier: Modifier = Modifier, singleLine: Boolean = true) {
    androidx.compose.foundation.text.BasicTextField(
        value = value, onValueChange = onChange,
        modifier = modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
            .background(T.cardSolid).border(1.dp, T.cline, RoundedCornerShape(12.dp))
            .padding(horizontal = 13.dp, vertical = 11.dp),
        singleLine = singleLine,
        textStyle = androidx.compose.ui.text.TextStyle(fontSize = 14.sp, color = T.ink),
        cursorBrush = androidx.compose.ui.graphics.SolidColor(T.ac),
        decorationBox = { inner -> if (value.isEmpty() && placeholder.isNotEmpty())
            Text(placeholder, fontSize = 14.sp, color = T.faint); inner() }
    )
}

@Composable
fun GearIcon(color: Color) {
    Canvas(Modifier.size(20.dp)) {
        val cx = size.width / 2; val cy = size.height / 2
        val outer = size.minDimension * 0.42f; val inner = size.minDimension * 0.32f
        val path = Path()
        for (i in 0 until 16) {
            val a = i * Math.PI.toFloat() / 8 - Math.PI.toFloat() / 2
            val rr = if (i % 2 == 0) outer else inner
            val x = cx + kotlin.math.cos(a) * rr; val y = cy + kotlin.math.sin(a) * rr
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        path.close()
        drawPath(path, color, style = Stroke(1.7f))
        drawCircle(color, size.minDimension * 0.12f, Offset(cx, cy), style = Stroke(1.7f))
    }
}
