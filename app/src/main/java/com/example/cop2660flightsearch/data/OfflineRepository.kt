package com.example.cop2660flightsearch.data

import kotlinx.coroutines.flow.Flow

// using flow from the database accessed using room
class OfflineRepository(
    private val airportDao: AirportDao,
    private val favoriteAirportDao: FavoriteAirportDao
) : AppRepository { // implements app repo functions for data injection

    // airports table, set AppRepository = OfflineRepository, needs override
    override fun getAirportSuggestions(searchTerm: String): Flow<List<AirportInfo>> = airportDao.getSuggestions(searchTerm = searchTerm)
    override fun getFlightsByDeparture(iataCode: String): Flow<List<AirportInfo>> = airportDao.getAvailableFlights(iataCode = iataCode)

    // favorites table, also needs override
    override suspend fun insertFavorite(favoriteAirport: FavoriteAirport) = favoriteAirportDao.insert(favoriteAirport = favoriteAirport)
    override suspend fun deleteFromFavorite(id: Int) = favoriteAirportDao.deleteById(id = id)

    override fun getFavoriteRouteList(): Flow<List<Route>> = favoriteAirportDao.getFavoriteRoutes()
}
