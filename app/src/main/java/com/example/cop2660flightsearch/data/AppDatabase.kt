package com.example.cop2660flightsearch.data

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.Room.databaseBuilder
import androidx.room3.RoomDatabase

// BusSchedule database
@Database(entities = [Airport::class, FavoriteAirport::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun airportDao(): AirportDao
    abstract fun favoriteAirportDao(): FavoriteAirportDao // autogen

    companion object {
        @Volatile
        private var Instance: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context = context, AppDatabase::class.java, "flight_search.db"
                )
                    .createFromAsset("database/flight_search.db")
                    .build()
                    .also {
                        Instance = it
                    }
            }
        }

    }
}