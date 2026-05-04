package com.example.cop2660flightsearch.data

import androidx.room3.Dao
import androidx.room3.Query
import kotlinx.coroutines.flow.Flow

// based on bus schedule, using airport.kt, data access object
@Dao
interface AirportDao {
    @Query("""
             SELECT iata_code AS iataCode,
             
             FROM airport
             
             WHERE iata_code LIKE '%' || :searchTerm || '%' OR name LIKE '%' || :searchTerm || '%'
             
             ORDER BY passengers DESC
            """)
    fun getSuggestions(searchTerm: String): Flow<List<AirportInfo>>
    // SQL query finds results from entered string with surrounding wildcards and
    // returns result ordered by passengers, becomes getResults

    @Query("""
        SELECT iata_code AS iataCode,
        name AS fullAirportName
        
        FROM airport
        
        WHERE iata_code = :iataCode
        
        ORDER BY passengers DESC
    """)
    fun getAvailableFlights(iataCode: String): Flow<List<AirportInfo>>
    // SQL query will show ALL airport flights from matching selected iata_code
    // and return results, becomes getByIataCode
}