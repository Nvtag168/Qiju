package com.ren.qiju

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** 今天页（v11.27 第 21 屏）：一片天，五个时刻；步数折钱，夜里结算。 */
@Composable
fun TodayScreen(store: LifeStore, version: Int, onChanged: () -> Unit) {
    var earned by remember { mutableStateOf(4.21) }
    var collected by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp)) {
        Spacer(Modifier.height(26.dp))
        DayHeader("今天", "十二月十一日 · 周五 · 合肥 阴 8°", skyPhase = 1)
        Spacer(Modifier.height(22.dp))

        Text("今天走了", fontSize = Ty.body, color = T.mut)
        Spacer(Modifier.height(10.dp))
        BigFigure("8,432", "步")
        Spacer(Modifier.height(12.dp))
        Text("折 ¥4.21 · 还差 1,568 步到 10,000", fontSize = Ty.body, color = T.ink2)
        Spacer(Modifier.height(16.dp))
        Prog(0.8432f)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("0", fontSize = Ty.note, color = T.faint)
            Text("10,000", fontSize = Ty.note, color = T.faint)
        }

        Spacer(Modifier.height(20.dp))
        PaperCard {
            RowLine("走到 10,000 步", "+¥0.78", rightColor = T.warm)
            RowLine("连续走满一周", "+¥2.00")
            RowLine("换过两顿好的", "−¥21.40", last = true)
        }

        Spacer(Modifier.height(16.dp))
        NightCard {
            Text("今夜结算", fontSize = Ty.body, color = T.nightSub)
            Spacer(Modifier.height(8.dp))
            BigFigure(if (collected) "¥0.00" else "¥${String.format("%.2f", earned)}", night = true)
            Spacer(Modifier.height(8.dp))
            Text("本月累计 ¥81.4 · 两顿好的已经吃到肚子里", fontSize = Ty.body, color = T.nightSub)
            Spacer(Modifier.height(14.dp))
            RowLine("睡得", "6h42", night = true)
            RowLine("本周走得最多", "周六 15,204", night = true, last = true)
            Spacer(Modifier.height(14.dp))
            NightButton(if (collected) "已经收下了" else "腿赚的，收下") {
                if (!collected) { collected = true; earned = 0.0; onChanged() }
            }
        }
        Spacer(Modifier.height(110.dp))
    }
}
