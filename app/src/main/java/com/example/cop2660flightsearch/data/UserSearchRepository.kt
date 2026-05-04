package com.example.cop2660flightsearch.data

import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import androidx.datastore.preferences.core.Preferences
// again, import the CORRECT version of Preferences.Core instead of java.util

// store the preferences of the user using DataStore so when user reopens all, search text
// will prepopulate
class UserSearchRepository(
    private val dataStore: DataStore<Preferences> // setup dataStore
) {
    private companion object { // for single DataStore instance to hold keys
        val Search_Term = stringPreferencesKey("search_term")
        const val TAG = "UserSearchRepository"

    }

    // save the previously entered search entry to repopulate later
    suspend fun saveSearchedText(searchedText: String) {
        dataStore.edit { preferences ->
            preferences[Search_Term] = searchedText
        }
    }

    // define searchedText
    val searchedText: Flow<String> = dataStore.data
        .catch {
            ///Using the is keyword to check data type
            if (it is IOException) {
                Log.e(TAG, "Error reading user search preferences.", it)
                ///By emitting emptyPreferences() if there is an error, the map function can
                // still map to the default value.
                emit(emptyPreferences())
            } else {
                throw it
            }
        }
        .map { preferences ->
            preferences[Search_Term] ?: ""
        }
}