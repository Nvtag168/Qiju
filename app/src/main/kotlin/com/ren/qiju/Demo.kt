package com.ren.qiju

/** 示例数据：id 以 seed- 开头，清除只删这些。 */
object Demo {
    const val PREFIX = "seed-"
    fun isSeed(id: String): Boolean = id.startsWith(PREFIX)
}
