package com.quantumpick.lottery.domain

import com.quantumpick.lottery.data.model.LotteryGame
import com.quantumpick.lottery.data.model.StatisticalFilters

object FilterEngine {

    fun validate(numbers: List<Int>, game: LotteryGame, filters: StatisticalFilters): Boolean {
        if (!game.useFilters) return true

        if (filters.sumRangeEnabled && !passesSumRange(numbers, game)) return false
        if (filters.groupDistributionEnabled && !passesGroupDistribution(numbers, game)) return false
        if (filters.antiPopularEnabled && !passesAntiPopular(numbers, game)) return false
        if (filters.consecutiveCapEnabled && !passesConsecutiveCap(numbers, game)) return false

        return true
    }

    /** Filter 1: Sum of picked numbers must fall within game.sumRange */
    private fun passesSumRange(numbers: List<Int>, game: LotteryGame): Boolean {
        val sum = numbers.sum()
        return sum in game.sumRange
    }

    /** Filter 2: Numbers must span at least game.minGroups different groups (1-9, 10-19, etc.) */
    private fun passesGroupDistribution(numbers: List<Int>, game: LotteryGame): Boolean {
        val groups = numbers.map { it / 10 }.toSet().size
        return groups >= game.minGroups
    }

    /** Filter 3: Reject known popular sequences */
    private fun passesAntiPopular(numbers: List<Int>, game: LotteryGame): Boolean {
        val sorted = numbers.sorted()

        // Reject sequential runs like 1-2-3-4-5
        if (isSequential(sorted)) return false

        // Reject evenly spaced patterns like 5-10-15-20-25
        if (isEvenlySpaced(sorted)) return false

        // Reject all-birthday-biased (all numbers <= 31)
        if (sorted.all { it <= 31 } && game.mainPool.last > 31) return false

        return true
    }

    /** Filter 4: No more than game.maxConsecutive back-to-back numbers */
    private fun passesConsecutiveCap(numbers: List<Int>, game: LotteryGame): Boolean {
        val sorted = numbers.sorted()
        var consecutive = 1
        for (i in 1 until sorted.size) {
            if (sorted[i] == sorted[i - 1] + 1) {
                consecutive++
                if (consecutive > game.maxConsecutive) return false
            } else {
                consecutive = 1
            }
        }
        return true
    }

    private fun isSequential(sorted: List<Int>): Boolean {
        if (sorted.size < 3) return false
        return sorted.zipWithNext().all { (a, b) -> b == a + 1 }
    }

    private fun isEvenlySpaced(sorted: List<Int>): Boolean {
        if (sorted.size < 3) return false
        val gap = sorted[1] - sorted[0]
        if (gap == 0) return false
        return sorted.zipWithNext().all { (a, b) -> b - a == gap }
    }
}
