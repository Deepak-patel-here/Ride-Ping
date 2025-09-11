package com.deepakjetpackcompose.rideping.domain.util

import com.deepakjetpackcompose.rideping.R
import com.deepakjetpackcompose.rideping.domain.model.OnBoardingModel

object OnBoardingData {

    fun getOnBoardingData(): List<OnBoardingModel>{
        val list = listOf(
            OnBoardingModel(
                image = R.drawable.metro_track,
                title = "Track Metro in Real-Time",
                subTitle = "Get live updates of trains on your route and never miss where your metro is."
            ),
            OnBoardingModel(
                image = R.drawable.alert,
                title = "Smart Station Alerts",
                subTitle = "Set a reminder for your stop and we’ll notify you one station before arrival."
            ),
            OnBoardingModel(
                image = R.drawable.easy_travel,
                title = "Make Your Journey Easy",
                subTitle = "Relax and travel stress-free, RidePing keeps track so you don’t have to."
            )
        )

        return list
    }
}