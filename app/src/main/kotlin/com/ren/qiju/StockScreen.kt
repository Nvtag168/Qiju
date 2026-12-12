package com.ren.qiju

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** 采买页（v11.27 第 24 屏，v11 新增）：快没了的先记下，库存水位一眼看清。 */
@Composable
fun StockScreen(store: LifeStore, version: Int, onChanged: () -> Unit) {
    var added by remember { mutableStateOf(false) }
    val stocks = remember(version) { store.stocks() }
    val sum = store.stockSum()

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp)) {
        Spacer(Modifier.height(26.dp))
        DayHeader("采买", "快没了的先记下，别等用完才想起。", skyPhase = 4)
        Spacer(Modifier.height(22.dp))

        PaperCard {
            BlockTitle("购物单", "${stocks.size} 件")
            Spacer(Modifier.height(4.dp))
            if (stocks.isEmpty()) {
                Text("清单是空的。", fontSize = Ty.body, color = T.faint)
            } else {
                stocks.forEachIndexed { i, s ->
                    RowLine(s.name, "¥${String.format("%.2f", s.price)}",
                        sub = s.left, last = i == stocks.size - 1)
                }
            }
            Spacer(Modifier.height(10.dp))
            Text("三件合计 ¥${String.format("%.2f", sum)} · 下楼一趟就够。",
                fontSize = Ty.body, color = T.ink2)
        }

        Spacer(Modifier.height(14.dp))
        PButton("＋ 加到清单") { added = !added }

        if (added) {
            Spacer(Modifier.height(10.dp))
            PaperCard {
                Text("试着加一件快用完的，库存水位会跟着显示。", fontSize = Ty.body, color = T.mut)
            }
        }

        Spacer(Modifier.height(14.dp))
        NightCard {
            Text("本月日用", fontSize = Ty.body, color = T.nightSub)
            Spacer(Modifier.height(8.dp))
            BigFigure("¥86.40", night = true)
            Spacer(Modifier.height(8.dp))
            Text("占支出 6.7% · 比上月少 12", fontSize = Ty.body, color = T.nightSub)
            Spacer(Modifier.height(14.dp))
            BlockTitle("库存水位", night = true)
            Spacer(Modifier.height(6.dp))
            stocks.forEach { s ->
                Row {
                    Text(s.name, fontSize = Ty.body, color = T.nightInk, modifier = Modifier.width(72.dp))
                    Box(Modifier.weight(1f).padding(top = 4.dp)) { Prog(s.pct / 100f, night = true) }
                    Spacer(Modifier.width(8.dp))
                    Text("${s.pct}%", fontSize = Ty.note, color = T.nightSub)
                }
                Spacer(Modifier.height(8.dp))
            }
        }
        Spacer(Modifier.height(110.dp))
    }
}
