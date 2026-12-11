package com.ren.qiju

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/** 一件欠账：按天计息 */
data class Debt(
    val id: String,
    val title: String,
    val days: Double,       // 拖了几天
    val ratePerDay: Double = 2.4,
    val done: Boolean = false
)

/** 一处吃喝：食物彩票的候选 + 红黑榜 */
data class Food(
    val id: String,
    val name: String,
    val price: Double,
    val note: String,
    val times: Int,
    val red: Boolean = false
)

/** 一件要买的日用 */
data class Stock(
    val id: String,
    val name: String,
    val price: Double,
    val left: String,
    val pct: Int           // 库存水位 0..100
)

class LifeStore(ctx: Context) {
    private val debtFile = File(ctx.filesDir, "debts.json")
    private val foodFile = File(ctx.filesDir, "foods.json")
    private val stockFile = File(ctx.filesDir, "stocks.json")
    private var debtCache: MutableList<Debt>? = null
    private var foodCache: MutableList<Food>? = null
    private var stockCache: MutableList<Stock>? = null

    init {
        if (!debtFile.exists()) {
            val list = mutableListOf(
                Debt("seed-d1", "给导师回邮件", 13.0),
                Debt("seed-d2", "补交实验报告", 10.0),
                Debt("seed-d3", "预约校医院", 8.0)
            )
            debtCache = list; saveDebts(list)
        }
        if (!foodFile.exists()) {
            val list = mutableListOf(
                Food("seed-f1", "二食堂二楼小炒", 17.0, "锅气够，不贵", 1),
                Food("seed-f2", "西门麻辣烫", 22.0, "稳定好吃，不冒险", 3, red = true),
                Food("seed-f3", "兰州拉面", 15.0, "窗口不用排队", 2),
                Food("seed-f4", "校门口黄焖鸡", 20.0, "偶尔吃一次", 1, red = true)
            )
            foodCache = list; saveFoods(list)
        }
        if (!stockFile.exists()) {
            val list = mutableListOf(
                Stock("seed-s1", "抽纸", 12.9, "还剩 2 卷", 22),
                Stock("seed-s2", "洗衣液", 19.9, "还能洗 1 次", 8),
                Stock("seed-s3", "牙膏", 8.5, "挤不出来了", 4)
            )
            stockCache = list; saveStocks(list)
        }
    }

    private fun loadDebts(): MutableList<Debt> {
        debtCache?.let { return it }
        val list = mutableListOf<Debt>()
        if (debtFile.exists()) runCatching {
            val arr = JSONArray(debtFile.readText())
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                list.add(Debt(o.optString("id"), o.optString("title"), o.optDouble("days"),
                    o.optDouble("ratePerDay", 2.4), o.optBoolean("done")))
            }
        }
        debtCache = list; return list
    }
    private fun saveDebts(list: List<Debt>) {
        val arr = JSONArray()
        list.forEach { arr.put(JSONObject().put("id", it.id).put("title", it.title)
            .put("days", it.days).put("ratePerDay", it.ratePerDay).put("done", it.done)) }
        runCatching { debtFile.writeText(arr.toString()) }
    }
    fun debts(): List<Debt> = loadDebts().filter { !it.done }.sortedByDescending { it.days }
    fun debtSum(): Double = debts().sumOf { minOf(it.days, 15.0) * it.ratePerDay }
    fun finishDebt(id: String) { val l = loadDebts(); val i = l.indexOfFirst { it.id == id }
        if (i >= 0) l[i] = l[i].copy(done = true); saveDebts(l) }

    private fun loadFoods(): MutableList<Food> {
        foodCache?.let { return it }
        val list = mutableListOf<Food>()
        if (foodFile.exists()) runCatching {
            val arr = JSONArray(foodFile.readText())
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                list.add(Food(o.optString("id"), o.optString("name"), o.optDouble("price"),
                    o.optString("note"), o.optInt("times"), o.optBoolean("red")))
            }
        }
        foodCache = list; return list
    }
    private fun saveFoods(list: List<Food>) {
        val arr = JSONArray()
        list.forEach { arr.put(JSONObject().put("id", it.id).put("name", it.name)
            .put("price", it.price).put("note", it.note).put("times", it.times).put("red", it.red)) }
        runCatching { foodFile.writeText(arr.toString()) }
    }
    fun foods(): List<Food> = loadFoods()
    fun drawFood(): Food? = loadFoods().shuffled().firstOrNull()
    fun redCount(): Int = loadFoods().count { it.red }

    private fun loadStocks(): MutableList<Stock> {
        stockCache?.let { return it }
        val list = mutableListOf<Stock>()
        if (stockFile.exists()) runCatching {
            val arr = JSONArray(stockFile.readText())
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                list.add(Stock(o.optString("id"), o.optString("name"), o.optDouble("price"),
                    o.optString("left"), o.optInt("pct")))
            }
        }
        stockCache = list; return list
    }
    private fun saveStocks(list: List<Stock>) {
        val arr = JSONArray()
        list.forEach { arr.put(JSONObject().put("id", it.id).put("name", it.name)
            .put("price", it.price).put("left", it.left).put("pct", it.pct)) }
        runCatching { stockFile.writeText(arr.toString()) }
    }
    fun stocks(): List<Stock> = loadStocks()
    fun stockSum(): Double = loadStocks().sumOf { it.price }
    fun refill(id: String) { val l = loadStocks(); l.removeAll { it.id == id }; saveStocks(l) }

    fun demoCount(): Int = loadDebts().count { Demo.isSeed(it.id) } +
        loadFoods().count { Demo.isSeed(it.id) } + loadStocks().count { Demo.isSeed(it.id) }
    fun clearDemo() {
        debtCache = loadDebts().filterNot { Demo.isSeed(it.id) }.toMutableList(); saveDebts(debtCache!!)
        foodCache = loadFoods().filterNot { Demo.isSeed(it.id) }.toMutableList(); saveFoods(foodCache!!)
        stockCache = loadStocks().filterNot { Demo.isSeed(it.id) }.toMutableList(); saveStocks(stockCache!!)
    }
}
