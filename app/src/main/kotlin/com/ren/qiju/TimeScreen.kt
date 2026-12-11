package com.ren.qiju

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** 时间页（v11.27 第 22 屏）：欠自己的，按天计息。 */
@Composable
fun TimeScreen(store: LifeStore, version: Int, onChanged: () -> Unit) {
    val debts = remember(version) { store.debts() }
    val sum = remember(version) { store.debtSum() }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp)) {
        Spacer(Modifier.height(12.dp))
        DayHeader("时间", "欠自己的，按天计息。", skyPhase = 2)
        Spacer(Modifier.height(16.dp))

        Text("跑步连续", fontSize = Ty.body, color = T.mut)
        Spacer(Modifier.height(10.dp))
        BigFigure("47", "天")
        Spacer(Modifier.height(12.dp))
        Text("下一块碑 50 天 · 还差 3 天", fontSize = Ty.body, color = T.ink2)

        Spacer(Modifier.height(14.dp))
        PaperCard {
            BlockTitle("拖延账单", "按天计息")
            Spacer(Modifier.height(4.dp))
            if (debts.isEmpty()) {
                Text("没有欠着的了，清爽。", fontSize = Ty.body, color = T.faint)
            } else {
                debts.forEach { d ->
                    RowLine("${d.title} · 拖 ${d.days.toInt()} 天",
                        "${String.format("%.1f", minOf(d.days, 15.0) * d.ratePerDay)} 天",
                        sub = "每天 2.4 元，封顶 15 天",
                        last = false)
                }
                Spacer(Modifier.height(4.dp))
                Text("共欠 ¥${String.format("%.2f", sum)} · 每天 2.4 元，封顶 15 天。",
                    fontSize = Ty.body, color = T.ink2)
                Spacer(Modifier.height(12.dp))
                PButton("先清掉一件") {
                    debts.firstOrNull()?.let { store.finishDebt(it.id); onChanged() }
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        NightCard {
            Text("这一年的存款", fontSize = Ty.body, color = T.nightSub)
            Spacer(Modifier.height(8.dp))
            BigFigure("+3.5", "h", night = true)
            Spacer(Modifier.height(8.dp))
            Text("做过的只增不减 · 早起 21 次，读完 4 本", fontSize = Ty.body, color = T.nightSub)
        }
        Spacer(Modifier.height(110.dp))
    }
}
