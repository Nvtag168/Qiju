package com.ren.qiju

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** 我的页（v11.27 第 25 屏）：一年攒下什么；设置/示例/日志收进齿轮。 */
@Composable
fun MeScreen(store: LifeStore, version: Int, onChanged: () -> Unit) {
    var sheet by remember { mutableStateOf(false) }
    var remindOn by remember { mutableStateOf(true) }
    var confirmClear by remember { mutableStateOf(false) }
    var toast by remember { mutableStateOf("") }

    val debts = remember(version) { store.debts() }
    val foods = remember(version) { store.foods() }
    val stocks = remember(version) { store.stocks() }
    val demoN = remember(version) { store.demoCount() }

    Box(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp)) {
            Spacer(Modifier.height(12.dp))
            DayHeader("起居 · 我的", "十二月 · 日子在往前走，数得出来。", skyPhase = 4,
                gear = true, onGear = { sheet = true })
            Spacer(Modifier.height(20.dp))

            Text("连续", fontSize = Ty.body, color = T.mut)
            Spacer(Modifier.height(10.dp))
            BigFigure("47", "天")
            Spacer(Modifier.height(12.dp))
            Text("步子没停 · 睡眠还差 18 分", fontSize = Ty.body, color = T.ink2)

            Spacer(Modifier.height(20.dp))
            val grid = listOf(
                "¥81.4" to "本月所得", "8,432" to "日均步数",
                "6h42" to "平均睡眠", "${foods.size} 天" to "记过的味道"
            )
            grid.chunked(2).forEach { row ->
                PaperCard {
                    Row(Modifier.fillMaxWidth()) {
                        row.forEach { (num, label) ->
                            Column(Modifier.weight(1f)) {
                                Text(num, fontSize = 20.sp, fontWeight = FontWeight.Bold,
                                    fontFamily = T.serif, color = T.ac)
                                Spacer(Modifier.height(3.dp))
                                Text(label, fontSize = Ty.note, color = T.faint)
                            }
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
            }

            Spacer(Modifier.height(4.dp))
            NightCard {
                BlockTitle("还在欠着的", "${debts.size} 件", night = true)
                Spacer(Modifier.height(6.dp))
                if (debts.isEmpty()) Text("都清了。", fontSize = Ty.body, color = T.nightSub)
                else debts.take(3).forEachIndexed { i, d ->
                    RowLine(d.title, "${d.days.toInt()} 天", night = true, last = i == minOf(debts.take(3).size, 3) - 1)
                }
                Spacer(Modifier.height(12.dp))
                Text("本月日用 ¥86.40 · 库存 ${stocks.size} 件在盯",
                    fontSize = Ty.body, color = T.nightSub)
            }
            Spacer(Modifier.height(14.dp))
            Text("想调设置、看更新日志，点右上角的齿轮", fontSize = 12.sp, color = T.faint,
                modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(110.dp))
        }

        AnimatedVisibility(visible = sheet, enter = fadeIn(tween(200)), exit = fadeOut(tween(180)),
            modifier = Modifier.fillMaxSize()) {
            Box(Modifier.fillMaxSize()) {
                Box(Modifier.fillMaxSize().background(Color(0x66000000))
                    .pressClickable { sheet = false })
                Column(Modifier.fillMaxWidth().align(Alignment.BottomCenter)
                    .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp))
                    .background(T.cardSolid).padding(20.dp).verticalScroll(rememberScrollState())) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically) {
                        Text("设置与日志", fontSize = 18.sp, fontWeight = FontWeight.Bold,
                            fontFamily = T.serif, color = T.ink)
                        Text("×", fontSize = 24.sp, color = T.mut,
                            modifier = Modifier.pressClickable { sheet = false })
                    }
                    Spacer(Modifier.height(16.dp))
                    BlockTitle("设置")
                    Spacer(Modifier.height(8.dp))
                    Row(Modifier.fillMaxWidth().padding(vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("记账提醒", fontSize = 14.sp, color = T.ink)
                            Text("睡前提醒结一次账", fontSize = Ty.note, color = T.faint)
                        }
                        Switch(remindOn) { remindOn = !remindOn }
                    }
                    Spacer(Modifier.height(12.dp))
                    BlockTitle("示例数据", "现有 $demoN 条")
                    Spacer(Modifier.height(8.dp))
                    PButton(if (confirmClear) "再点一次确认" else "清除示例") {
                        if (confirmClear) { store.clearDemo(); onChanged(); confirmClear = false; toast = "示例已清空" }
                        else confirmClear = true
                    }
                    Spacer(Modifier.height(16.dp))
                    BlockTitle("更新日志", CURRENT_VERSION)
                    Spacer(Modifier.height(10.dp))
                    RELEASES.forEach { r ->
                        Column(Modifier.padding(bottom = 12.dp)) {
                            Text("${r.version} · ${r.date}", fontSize = 13.sp,
                                fontWeight = FontWeight.Bold, color = T.ac)
                            r.points.forEach { Text("· $it", fontSize = 12.sp, color = T.ink2, lineHeight = 19.sp) }
                        }
                    }
                    Spacer(Modifier.height(24.dp))
                }
            }
        }

        if (toast.isNotEmpty()) {
            LaunchedEffect(toast) { kotlinx.coroutines.delay(1600); toast = "" }
            Box(Modifier.align(Alignment.Center).clip(RoundedCornerShape(12.dp))
                .background(Color(0xDD2A3350)).padding(horizontal = 20.dp, vertical = 12.dp)) {
                Text(toast, fontSize = 14.sp, color = Color.White)
            }
        }
    }
}
