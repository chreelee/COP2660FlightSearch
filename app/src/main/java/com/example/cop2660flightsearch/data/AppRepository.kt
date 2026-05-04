package com.example.cop2660flightsearch.data

import kotlinx.coroutines.flow.Flow

// sets up connection to data layer
interface AppRepository {
    // airports table
    fun getAirportSuggestions(searchTerm: String): Flow<List<AirportInfo>>
    fun getFlightsByDeparture(iataCode: String): Flow<List<AirportInfo>>

    // favorites table
    suspend fun insertFavorite(favoriteAirport: FavoriteAirport)
    suspend fun deleteFromFavorite(id: Int)

    fun getFavoriteRouteList(): Flow<List<Route>>
}

