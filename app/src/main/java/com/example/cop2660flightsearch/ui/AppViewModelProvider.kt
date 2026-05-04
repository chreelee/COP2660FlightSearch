package com.example.cop2660flightsearch.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.cop2660flightsearch.FlightSearchApplication

// setup ViewModel factory that uses HomeViewModel with repositories for airport and user search
object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            HomeViewModel( // pass in repositories
                inventoryApplication().container.appRepository,
                inventoryApplication().userSearchRepository
            )
        }
    }
}


fun CreationExtras.inventoryApplication(): FlightSearchApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as FlightSearchApplication)