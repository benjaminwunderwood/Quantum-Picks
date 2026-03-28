package com.quantumpick.lottery.data.model

data class StatisticalFilters(
    val sumRangeEnabled: Boolean = true,
    val groupDistributionEnabled: Boolean = true,
    val antiPopularEnabled: Boolean = false,
    val consecutiveCapEnabled: Boolean = false
) {
    val activeCount: Int
        get() = listOf(
            sumRangeEnabled,
            groupDistributionEnabled,
            antiPopularEnabled,
            consecutiveCapEnabled
        ).count { it }

    companion object {
        val FREE_DEFAULT = StatisticalFilters(
            sumRangeEnabled = true,
            groupDistributionEnabled = true,
            antiPopularEnabled = false,
            consecutiveCapEnabled = false
        )

        val PRO_DEFAULT = StatisticalFilters(
            sumRangeEnabled = true,
            groupDistributionEnabled = true,
            antiPopularEnabled = true,
            consecutiveCapEnabled = true
        )
    }
}
