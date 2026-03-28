package com.quantumpick.lottery.domain

import com.quantumpick.lottery.data.model.GeneratedPick
import com.quantumpick.lottery.data.model.LotteryGame
import com.quantumpick.lottery.data.model.StatisticalFilters
import kotlin.random.Random

object NumberGenerator {

    private const val MAX_ATTEMPTS = 5000

    fun generate(game: LotteryGame, filters: StatisticalFilters): GeneratedPick {
        val mainNumbers = generateMainNumbers(game, filters)
        val bonusNumber = generateBonusNumber(game)
        return GeneratedPick(
            gameId = game.id,
            mainNumbers = mainNumbers,
            bonusNumber = bonusNumber,
            sum = mainNumbers.sum()
        )
    }

    fun generateBatch(game: LotteryGame, filters: StatisticalFilters, count: Int = 5): List<GeneratedPick> {
        return (1..count).map { generate(game, filters) }
    }

    private fun generateMainNumbers(game: LotteryGame, filters: StatisticalFilters): List<Int> {
        if (!game.useFilters) {
            return generateRawNumbers(game)
        }

        repeat(MAX_ATTEMPTS) {
            val numbers = generateRawNumbers(game)
            if (FilterEngine.validate(numbers, game, filters)) {
                return numbers
            }
        }

        // Fallback: return unfiltered numbers after max attempts
        return generateRawNumbers(game)
    }

    private fun generateRawNumbers(game: LotteryGame): List<Int> {
        return if (game.allowRepeats) {
            // Pick 3/4/5: digits 0-9 with repeats allowed
            (1..game.mainPickCount).map {
                Random.nextInt(game.mainPool.first, game.mainPool.last + 1)
            }
        } else {
            // Standard lottery: unique numbers, sorted
            game.mainPool.shuffled().take(game.mainPickCount).sorted()
        }
    }

    private fun generateBonusNumber(game: LotteryGame): Int? {
        val pool = game.bonusPool ?: return null
        if (game.bonusPickCount == 0) return null
        return Random.nextInt(pool.first, pool.last + 1)
    }
}
