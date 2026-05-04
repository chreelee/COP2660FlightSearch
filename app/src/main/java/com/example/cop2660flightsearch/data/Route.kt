package com.example.cop2660flightsearch.data

// describes for a specific favorite route the departure and destination airport info
class Route (
    val id: Int = 0, // initialize value, use parentheses instead of { }
    val departureIATACode: String,
    val destinationIATACode: String,
    val departureAirport: String,
    val destinationAirport: String
)
