package com.example.cop2660flightsearch.data

import androidx.room3.Entity
import androidx.room3.ColumnInfo
import androidx.room3.PrimaryKey

// describes the specific airport info from the airport table
@Entity(tableName = "airport")
data class Airport(
    @PrimaryKey
    val id: Int,

    @ColumnInfo(name = "iata_code")
    val iataCode: String,

    @ColumnInfo(name = "name")
    val fullAirportName: String,

    @ColumnInfo(name = "passengers")
    val numberOfPassengersPerYear: Int
)
