package com.ren.qiju

/** 更新日志：每发一版，在最前面加一条。 */

const val CURRENT_VERSION = "v1.0.0.5"

data class Release(val version: String, val date: String, val points: List<String>)

val RELEASES: List<Release> = listOf(
    Release(
        "v1.0.0.5", "12-12", listOf(
            "切页动画去掉淡入，只留轻微放大，不再闪一下"
        )
    ),
    Release(
        "v1.0.0.4", "12-11", listOf(
            "正式版：从 v0.99 试用版转正",
            "昼卡顶部有亮边、底下有薄影，和暖沙纸分得开了",
            "夜卡左上角透出一点陶土暖光，深蓝不再是死板一块",
            "采买、吃喝的卡片不再和背景糊成一片"
        )
    ),
    Release("v0.99.99.99", "12-11", listOf(
        "照器物原型重做界面：暖沙纸 + 深蓝夜卡，昼夜交给标题右侧的小天穹",
        "五页：今天、时间、吃喝、采买、我的",
        "采买是新增的一页：快没了的先记下，库存水位一眼看清",
        "今天页步数折钱，夜里结算；时间页欠的账按天计息",
        "吃喝页食物彩票摇一下，摇出来就吃",
        "导航换成悬浮图标胶囊，设置/导出/日志收进「我的」的齿轮"
    ))
)
