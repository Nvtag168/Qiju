package com.ren.qiju

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** 起居 · 设计令牌（照 器物 v11.27）：一片暖沙纸 + 一张深蓝夜卡。 */
object T {
    // 昼：暖沙纸
    val paper = Color(0xFFE7CFAB)
    val paperTop = Color(0xFFF5E3CC)
    val card = Color(0xFFF8E6D4)
    val cardSolid = Color(0xFFFFF6E7)
    val cline = Color(0xFFD9BE99)
    val navbg = Color(0xFFF9EFDB)

    // 墨与字（暖纸用褐墨）
    val ink = Color(0xFF241C12)
    val ink2 = Color(0xFF4A3E2E)
    val mut = Color(0xFF8C7455)
    val faint = Color(0xFFA7947B)
    val line = Color(0xFFE3CFA8)
    val rowLine = Color(0x14607A4A)

    // 主色：陶土橙
    val ac = Color(0xFFC25E1E)
    val tint = Color(0xFFF0DAC1)

    // 太阳琥珀（图标与强调）
    val sun = Color(0xFFD9822B)
    // 红榜用的一点砖红
    val warm = Color(0xFFB4432F)
    // 字印白
    val sealText = Color(0xFFFFF8EC)

    // 夜卡：深蓝
    val night = Color(0xFF2A3350)
    val night2 = Color(0xFF202841)
    val nightLine = Color(0xFF4A5578)
    val nightInk = Color(0xFFF3E7D2)
    val nightSub = Color(0xFFBDB3A2)
    val nightAcc = Color(0xFFE9A24F)

    val rCard = 20.dp
    val rIn = 16.dp
    val rBtn = 14.dp
    val rChip = 999.dp

    val serif = FontFamily.Serif
    val sans = FontFamily.Default
}

object Ty {
    val ptitle = 27.sp
    val h3 = 16.5.sp
    val hnum = 52.sp
    val body = 13.sp
    val bodyS = 12.5.sp
    val note = 11.sp
    val tiny = 10.5.sp
    val btn = 14.5.sp
}
