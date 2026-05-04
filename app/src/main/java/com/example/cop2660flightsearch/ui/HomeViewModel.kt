package com.example.cop2660flightsearch.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cop2660flightsearch.data.AirportInfo
import com.example.cop2660flightsearch.data.AppRepository
import com.example.cop2660flightsearch.data.FavoriteAirport
import com.example.cop2660flightsearch.data.Route
import com.example.cop2660flightsearch.data.UserSearchRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// view model for FlightSearch app that contains method to access Room DB through
// AirportDao and FavoriteAirportDao
class HomeViewModel(
    private val appRepository: AppRepository,
    private val userSearchRepository: UserSearchRepository
) : ViewModel() {
    // establish flows for query and uiState to hold info in search and query result
    private val _queryFlow = MutableStateFlow("")
    val searchQuery = _queryFlow.asStateFlow()
    var resultUiState by mutableStateOf(ResultUiState())
        private set

    // initialize view model, and check for savedSearch in DataStore
    init {
        viewModelScope.launch {
            // set savedSearch to first value of DataStore of userSearchRepo
            val savedSearched=userSearchRepository.searchedText.first()
            // if it's not empty, update on query
            if (savedSearched.isNotEmpty()){
                onQueryChanged(savedSearched)
            }
        }
    }

    // fun onQueryChanged will update UI state, the query, and saved search from DataStore
    fun onQueryChanged(query: String) {
        resultUiState = resultUiState.copy(isDepartureSelected = false)
        _queryFlow.value = query
        viewModelScope.launch {
            userSearchRepository.saveSearchedText(query) // saveSearched instead of saveDSearched
        }
    }

    // update the suggestions Ui when typing in the search bar
    @OptIn(ExperimentalCoroutinesApi::class)
    val suggestionUiState: StateFlow<SuggestionUiState> =

        _queryFlow.flatMapLatest { query ->
            if (query.isBlank()) { // if there is no search query, show empty list
                flowOf(emptyList())
            } else {
                appRepository.getAirportSuggestions(query) // show search results
            }
        }
            .map { SuggestionUiState(it) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = SuggestionUiState()
            )


    // setup using appRepository to get list of flights from iataCode
    fun getListOfAvailableFlights(iataCode: String = resultUiState.departureInfo.iataCode): Flow<List<AirportInfo>> =
        appRepository.getFlightsByDeparture(iataCode)

    // setup UiState to show the favorite routes using getFavoriteRouteList data layer
    val favoriteRouteUiState : StateFlow<FavoriteRouteUiState> =
        appRepository.getFavoriteRouteList()
            .map { FavoriteRouteUiState(it) }
            .stateIn(
                scope=viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = FavoriteRouteUiState()
            )

    // updateDeparture will update the search field with the iata code and sets
    // departure info for the selected flight, setting boolean to true for isDepartureSelected
    fun updateDeparture(departureIATA: String, departureName: String) {
        onQueryChanged(departureIATA)

        resultUiState= resultUiState.copy(
            departureInfo = AirportInfo(departureIATA,departureName),
            isDepartureSelected = true)
    }


    // favorites, adding
    fun addToFavorites(destinationIATACode: String) {
        val favoriteAirport =
            FavoriteAirport(
                departureIATACode = resultUiState.departureInfo.iataCode,
                destinationIATACode = destinationIATACode
            )

        viewModelScope.launch {
            appRepository.insertFavorite(favoriteAirport)
        }
    }

    // favorites, remove using deleteFromFavorite that removed by ID
    fun removeFromFavorites(favoriteId: Int){
        viewModelScope.launch {
            appRepository.deleteFromFavorite(id=favoriteId)
        }
    }

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }

}

// UiStates for search bar, favorites, and results
data class SuggestionUiState(
    val suggestionList: List<AirportInfo> = emptyList(),
)

data class FavoriteRouteUiState(
    val routeList: List<Route> = emptyList()
)

// displays results of airport info including iata and name, sets boolean to false since
// no specified departure selected
data class ResultUiState(
    val departureInfo: AirportInfo = AirportInfo("",""),
    val isDepartureSelected: Boolean = false,
)