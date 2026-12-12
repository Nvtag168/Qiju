package com.ren.qiju

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** 吃喝页（v11.27 第 23 屏）：今晚吃什么都行，摇出来就吃。 */
@Composable
fun FoodScreen(store: LifeStore, version: Int, onChanged: () -> Unit) {
    var picked by remember { mutableStateOf(store.drawFood()) }
    var shake by remember { mutableIntStateOf(0) }
    val foods = remember(version) { store.foods() }
    val spins = remember { Animatable(0f) }

    LaunchedEffect(shake) {
        if (shake > 0) {
            spins.snapTo(0f)
            spins.animateTo(1f, tween(420))
        }
    }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp)) {
        Spacer(Modifier.height(26.dp))
        DayHeader("吃喝", "今晚吃什么都行，摇出来就吃。", skyPhase = 3)
        Spacer(Modifier.height(22.dp))

        Column(Modifier.graphicsLayer {
            translationY = (kotlin.math.sin(spins.value * Math.PI.toFloat() * 3f) * 10f).dp.toPx()
        }) {
            Text("¥${picked?.price?.toInt() ?: 22} · 步行 6 分钟", fontSize = Ty.body, color = T.mut)
            Spacer(Modifier.height(10.dp))
            Text(picked?.name ?: "摇一下", fontSize = 30.sp, fontWeight = FontWeight.Bold,
                fontFamily = T.serif, color = T.ink, lineHeight = 40.sp)
            Spacer(Modifier.height(10.dp))
            Text("这周第 ${picked?.times ?: 1} 次 · ${picked?.note ?: ""}",
                fontSize = Ty.body, color = T.mut)
        }
        Spacer(Modifier.height(18.dp))
        PButton("摇一下") { picked = store.drawFood(); shake++; onChanged() }

        Spacer(Modifier.height(16.dp))
        PaperCard {
            BlockTitle("常去的", "${foods.size} 家")
            Spacer(Modifier.height(4.dp))
            foods.take(3).forEachIndexed { i, f ->
                RowLine(f.name, "¥${f.price.toInt()}", sub = f.note, last = i == minOf(foods.take(3).size, 3) - 1)
            }
        }

        Spacer(Modifier.height(14.dp))
        NightCard {
            BlockTitle("十二月 · 记了 9 天", night = true)
            Spacer(Modifier.height(8.dp))
            Text("红榜 ${store.redCount()} 家 · 黑榜 0 家。", fontSize = Ty.body, color = T.nightInk)
            Spacer(Modifier.height(6.dp))
            Text("花在吃上 ¥612 · 占支出的 34%。", fontSize = Ty.body, color = T.nightSub)
        }
        Spacer(Modifier.height(110.dp))
    }
}
