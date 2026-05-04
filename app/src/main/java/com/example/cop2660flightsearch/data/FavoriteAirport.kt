package com.example.cop2660flightsearch.data

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.Index
import androidx.room3.PrimaryKey

@Entity(
    tableName = "favorite",
    indices = [
        Index( // auto gen, table entity info to setup index of favorite table to be filled
            value = ["departure_code", "destination_code"],
            unique = true
        )]
)

data class FavoriteAirport( // same as airport data class with different columns
    @PrimaryKey
    val id: Int = 0,

    @ColumnInfo(name = "departure_code")
    val departureIATACode: String,

    @ColumnInfo(name = "destination_code")
    val destinationIATACode: String
)