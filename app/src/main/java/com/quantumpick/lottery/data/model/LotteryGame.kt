package com.quantumpick.lottery.data.model

enum class GameCategory {
    MULTISTATE,
    CALIFORNIA,
    FLORIDA,
    GEORGIA,
    ILLINOIS,
    MICHIGAN,
    NEW_JERSEY,
    NEW_YORK,
    NORTH_CAROLINA,
    OHIO,
    PENNSYLVANIA,
    TEXAS,
    VIRGINIA,
    WASHINGTON,
    DAILY
}

data class LotteryGame(
    val id: String,
    val name: String,
    val mainPool: IntRange,
    val mainPickCount: Int,
    val bonusPool: IntRange? = null,
    val bonusPickCount: Int = 0,
    val jackpotOdds: String,
    val sumRange: IntRange,
    val minGroups: Int,
    val maxConsecutive: Int,
    val icon: Int = 0,
    val category: GameCategory,
    val allowRepeats: Boolean = false,
    val useFilters: Boolean = true
)
