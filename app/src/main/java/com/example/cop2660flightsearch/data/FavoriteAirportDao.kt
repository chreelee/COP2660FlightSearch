package com.example.cop2660flightsearch.data

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import kotlinx.coroutines.flow.Flow

@Dao

interface FavoriteAirportDao { // just like AirportDao using FavoriteAirport data class
    // setup INSERT
    // prevent duplicate favorites through ignores
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(favoriteAirport: FavoriteAirport)

    // setup DELETE, when toggled unfavorited
    @Query(
        """
            DELETE
            
            FROM favorite
            
            WHERE id=:id
        """
    )
    suspend fun deleteById(id: Int) // delete by id as it is the primary key of the row

    // setup GET, to get all favorite airports, and join with airports table to display
    // the departure and destination info
    @Query(
        """
            SELECT 
                f.id,
                f.departure_code AS departureIATACode,
                f.destination_code AS destinationIATACode,
                departure.name AS departureAirport,
                destination.name AS destinationAirport
            
            FROM favorite f
            
            INNER JOIN airport AS departure ON f.departure_code = departure.iata_code
            
            INNER JOIN airport AS destination ON f.destination_code = destination.iata_code 
        """
    )
    fun getFavoriteRoutes(): Flow<List<Route>> // use to get the list

}