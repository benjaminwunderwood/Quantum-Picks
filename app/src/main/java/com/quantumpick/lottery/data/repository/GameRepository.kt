package com.quantumpick.lottery.data.repository

import com.quantumpick.lottery.data.model.GameCategory
import com.quantumpick.lottery.data.model.LotteryGame

object GameRepository {

    val allGames: List<LotteryGame> = listOf(
        LotteryGame(
            id = "rolling_cash_5",
            name = "Rolling Cash 5",
            mainPool = 1..39,
            mainPickCount = 5,
            jackpotOdds = "1:575,757",
            sumRange = 75..125,
            minGroups = 3,
            maxConsecutive = 2,
            category = GameCategory.OHIO
        ),
        LotteryGame(
            id = "powerball",
            name = "Powerball",
            mainPool = 1..69,
            mainPickCount = 5,
            bonusPool = 1..26,
            bonusPickCount = 1,
            jackpotOdds = "1:292,201,338",
            sumRange = 95..180,
            minGroups = 4,
            maxConsecutive = 2,
            category = GameCategory.MULTISTATE
        ),
        LotteryGame(
            id = "mega_millions",
            name = "Mega Millions",
            mainPool = 1..70,
            mainPickCount = 5,
            bonusPool = 1..25,
            bonusPickCount = 1,
            jackpotOdds = "1:302,575,350",
            sumRange = 100..185,
            minGroups = 4,
            maxConsecutive = 2,
            category = GameCategory.MULTISTATE
        ),
        LotteryGame(
            id = "lucky_for_life",
            name = "Lucky for Life",
            mainPool = 1..48,
            mainPickCount = 5,
            bonusPool = 1..18,
            bonusPickCount = 1,
            jackpotOdds = "1:30,821,472",
            sumRange = 85..155,
            minGroups = 3,
            maxConsecutive = 2,
            category = GameCategory.MULTISTATE
        ),
        LotteryGame(
            id = "cash4life",
            name = "Cash4Life",
            mainPool = 1..60,
            mainPickCount = 5,
            bonusPool = 1..4,
            bonusPickCount = 1,
            jackpotOdds = "1:21,846,048",
            sumRange = 100..200,
            minGroups = 4,
            maxConsecutive = 2,
            category = GameCategory.MULTISTATE
        ),
        LotteryGame(
            id = "lotto_america",
            name = "Lotto America",
            mainPool = 1..52,
            mainPickCount = 5,
            bonusPool = 1..10,
            bonusPickCount = 1,
            jackpotOdds = "1:25,989,600",
            sumRange = 100..175,
            minGroups = 4,
            maxConsecutive = 2,
            category = GameCategory.MULTISTATE
        ),

        // California
        LotteryGame(
            id = "superlotto_plus",
            name = "SuperLotto Plus",
            mainPool = 1..47,
            mainPickCount = 5,
            bonusPool = 1..27,
            bonusPickCount = 1,
            jackpotOdds = "1:41,416,353",
            sumRange = 85..155,
            minGroups = 4,
            maxConsecutive = 2,
            category = GameCategory.CALIFORNIA
        ),

        // Florida
        LotteryGame(
            id = "florida_lotto",
            name = "Florida Lotto",
            mainPool = 1..53,
            mainPickCount = 6,
            jackpotOdds = "1:22,957,480",
            sumRange = 120..200,
            minGroups = 4,
            maxConsecutive = 2,
            category = GameCategory.FLORIDA
        ),

        // Georgia
        LotteryGame(
            id = "georgia_fantasy_5",
            name = "Georgia Fantasy 5",
            mainPool = 1..42,
            mainPickCount = 5,
            jackpotOdds = "1:850,668",
            sumRange = 75..130,
            minGroups = 3,
            maxConsecutive = 2,
            category = GameCategory.GEORGIA
        ),

        // Illinois
        LotteryGame(
            id = "illinois_lotto",
            name = "Illinois Lotto",
            mainPool = 1..52,
            mainPickCount = 6,
            bonusPool = 1..52,
            bonusPickCount = 1,
            jackpotOdds = "1:20,358,520",
            sumRange = 115..205,
            minGroups = 4,
            maxConsecutive = 2,
            category = GameCategory.ILLINOIS
        ),

        // Michigan
        LotteryGame(
            id = "michigan_lotto_47",
            name = "Michigan Lotto 47",
            mainPool = 1..47,
            mainPickCount = 6,
            jackpotOdds = "1:10,737,573",
            sumRange = 100..190,
            minGroups = 4,
            maxConsecutive = 2,
            category = GameCategory.MICHIGAN
        ),

        // New Jersey
        LotteryGame(
            id = "jersey_cash_5",
            name = "Jersey Cash 5",
            mainPool = 1..45,
            mainPickCount = 5,
            bonusPool = 1..45,
            bonusPickCount = 1,
            jackpotOdds = "1:1,221,759",
            sumRange = 80..145,
            minGroups = 4,
            maxConsecutive = 2,
            category = GameCategory.NEW_JERSEY
        ),

        // New York
        LotteryGame(
            id = "new_york_lotto",
            name = "New York Lotto",
            mainPool = 1..59,
            mainPickCount = 6,
            bonusPool = 1..59,
            bonusPickCount = 1,
            jackpotOdds = "1:45,057,474",
            sumRange = 120..220,
            minGroups = 4,
            maxConsecutive = 2,
            category = GameCategory.NEW_YORK
        ),

        // North Carolina
        LotteryGame(
            id = "nc_cash_5",
            name = "NC Cash 5",
            mainPool = 1..43,
            mainPickCount = 5,
            jackpotOdds = "1:962,598",
            sumRange = 75..135,
            minGroups = 3,
            maxConsecutive = 2,
            category = GameCategory.NORTH_CAROLINA
        ),

        // Ohio
        LotteryGame(
            id = "classic_lotto",
            name = "Classic Lotto",
            mainPool = 1..49,
            mainPickCount = 6,
            jackpotOdds = "1:13,983,816",
            sumRange = 100..196,
            minGroups = 4,
            maxConsecutive = 2,
            category = GameCategory.OHIO
        ),

        // Pennsylvania
        LotteryGame(
            id = "pa_cash_5",
            name = "PA Cash 5",
            mainPool = 1..43,
            mainPickCount = 5,
            jackpotOdds = "1:962,598",
            sumRange = 75..135,
            minGroups = 3,
            maxConsecutive = 2,
            category = GameCategory.PENNSYLVANIA
        ),

        // Texas
        LotteryGame(
            id = "texas_lotto",
            name = "Texas Lotto",
            mainPool = 1..54,
            mainPickCount = 6,
            jackpotOdds = "1:25,827,165",
            sumRange = 120..210,
            minGroups = 4,
            maxConsecutive = 2,
            category = GameCategory.TEXAS
        ),

        // Virginia
        LotteryGame(
            id = "va_cash_5",
            name = "VA Cash 5",
            mainPool = 1..41,
            mainPickCount = 5,
            jackpotOdds = "1:749,398",
            sumRange = 70..125,
            minGroups = 3,
            maxConsecutive = 2,
            category = GameCategory.VIRGINIA
        ),

        // Washington
        LotteryGame(
            id = "wa_lotto",
            name = "WA Lotto",
            mainPool = 1..49,
            mainPickCount = 6,
            jackpotOdds = "1:13,983,816",
            sumRange = 100..196,
            minGroups = 4,
            maxConsecutive = 2,
            category = GameCategory.WASHINGTON
        ),

        LotteryGame(
            id = "pick_3",
            name = "Pick 3",
            mainPool = 0..9,
            mainPickCount = 3,
            jackpotOdds = "1:1,000",
            sumRange = 0..27,
            minGroups = 1,
            maxConsecutive = 3,
            category = GameCategory.DAILY,
            allowRepeats = true,
            useFilters = false
        ),
        LotteryGame(
            id = "pick_4",
            name = "Pick 4",
            mainPool = 0..9,
            mainPickCount = 4,
            jackpotOdds = "1:10,000",
            sumRange = 0..36,
            minGroups = 1,
            maxConsecutive = 4,
            category = GameCategory.DAILY,
            allowRepeats = true,
            useFilters = false
        ),
        LotteryGame(
            id = "pick_5",
            name = "Pick 5",
            mainPool = 0..9,
            mainPickCount = 5,
            jackpotOdds = "1:100,000",
            sumRange = 0..45,
            minGroups = 1,
            maxConsecutive = 5,
            category = GameCategory.DAILY,
            allowRepeats = true,
            useFilters = false
        )
    )

    fun getGame(id: String): LotteryGame? = allGames.find { it.id == id }

    fun getGamesByCategory(category: GameCategory): List<LotteryGame> =
        allGames.filter { it.category == category }
}
