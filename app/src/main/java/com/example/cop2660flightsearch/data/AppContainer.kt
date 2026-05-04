package com.example.cop2660flightsearch.data

import android.content.Context
import kotlin.getValue

interface AppContainer {
    val appRepository: AppRepository
}

class AppdataContainer(private val context: Context) : AppContainer {
    override val appRepository: AppRepository by lazy {
        // lazy searching of repository to use both DAOs to access favorite and airport database
        OfflineRepository(
            AppDatabase.getDatabase(context).airportDao(),
            AppDatabase.getDatabase(context).favoriteAirportDao()
        )
    }
}