package com.example.cop2660flightsearch.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import com.example.cop2660flightsearch.R
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.cop2660flightsearch.data.AirportInfo

// establish parameters for all flights
@Composable
fun allPossibleFlights(
    modifier: Modifier = Modifier, // set to front from compiler
    departureInfo: AirportInfo,
    availableFlights: List<AirportInfo>,
    onFavoriteClick: (String) -> Unit,
    title: String,
    isFavorite: Boolean
) {
    Column(
        modifier= Modifier
            .padding(
                start = 10.dp,
                end = 10.dp
            )
            .fillMaxSize(),
    ){
        Text( // title of available flights
            text = title,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            modifier=Modifier.padding(start = 5.dp)
        )

        Spacer(Modifier.height(15.dp))

        LazyColumn() { // lazy scrollable list of flights
            items(availableFlights, key = { it.iataCode }) { flight ->
                flightItem(
                    departure = departureInfo,
                    destination = flight,
                    modifier=Modifier.fillMaxWidth(),
                    onFavoriteClick=onFavoriteClick,
                    isFavorite=isFavorite,
                    onRemoveClick = {}
                )
            }
        }
    }
}


// flightItem shows detains from a single flight
@Composable
fun flightItem(
    modifier: Modifier = Modifier, // move to front from compiler
    id: Int = 0,
    departure: AirportInfo,
    destination: AirportInfo,
    onFavoriteClick: (String) -> Unit,
    onRemoveClick:(Int)->Unit,
    isFavorite: Boolean
) {
    Card( // is a rounded card component
        shape = RoundedCornerShape(
            topStart = 0.dp,
            topEnd = 20.dp, // Only this one is rounded
            bottomEnd = 0.dp,
            bottomStart = 0.dp
        ),
        elevation = CardDefaults.cardElevation(2.dp),
        modifier = modifier
            .padding(5.dp)
            .size(105.dp)
    ) {
        Row( // setup row
            modifier = Modifier
                .fillMaxSize()
                .padding(7.dp), // Add padding inside the card
            verticalAlignment = Alignment.CenterVertically // Align Star with Text center
        ) {
            Column( // setup column
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
                    .padding(5.dp),
                verticalArrangement = Arrangement.Center
            ) {
                routeInfo( // add departure and destination strings
                    label = stringResource(R.string.departure),
                    route = departure
                )
                Spacer(Modifier.height(7.dp))
                routeInfo(
                    label = stringResource(R.string.destination),
                    route = destination
                )
            }
            // setup Favorite icon display
            IconButton(onClick = {
                if (isFavorite) {
                    onRemoveClick(id)
                } else {
                    onFavoriteClick(destination.iataCode)
                }
            }) {
                Icon( // star icon
                    imageVector = if (isFavorite) Icons.Filled.Star else Icons.Outlined.StarBorder,
                    contentDescription = "Favorite",
                    modifier= Modifier.size(30.dp),
                    tint = if (isFavorite) Color(0xFF944B00) else Color.Gray // Gold if favorite
                )
            }
        }
    }
}

// routeInfo displays route info for a single flight
@Composable
fun routeInfo(
    label: String,
    route: AirportInfo
){
    Text(
        text = label,
        style = MaterialTheme.typography.bodySmall,
    )

    Row {
        Text( // iataCode text
            text = route.iataCode,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Bold,
        )

        Spacer(Modifier.width(5.dp))

        Text( // airport name text
            text = route.fullAirportName,
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray,
            maxLines = 1,
        )
    }
}