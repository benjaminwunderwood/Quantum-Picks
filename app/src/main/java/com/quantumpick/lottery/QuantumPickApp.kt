package com.quantumpick.lottery

import android.app.Application
import com.quantumpick.lottery.ads.AdManager
import com.quantumpick.lottery.ads.RewardedAdHelper

class QuantumPickApp : Application() {

    override fun onCreate() {
        super.onCreate()
        AdManager.initialize(this)
        RewardedAdHelper.load(this)
    }
}
