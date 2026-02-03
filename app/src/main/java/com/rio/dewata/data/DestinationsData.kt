package com.rio.dewata.data

import com.rio.dewata.R
import com.rio.dewata.model.Destination

object DestinationsData {
    val destinations = listOf(
        Destination(
            id = 1,
            name = "Garuda Wisnu Kencana (GWK)",
            description = "Patung raksasa Dewa Wisnu yang menjadi ikon Bali, dengan taman budaya seluas 240 hektar.",
            latitude = -8.814889,
            longitude = 115.166189,
            imageResId = R.drawable.gwk
        ),
        Destination(
            id = 2,
            name = "Pantai Kuta",
            description = "Pantai terkenal untuk sunset, surfing, dan aktivitas air lainnya dengan pasir putih.",
            latitude = -8.722803,
            longitude = 115.168285,
            imageResId = R.drawable.kuta
        ),
        Destination(
            id = 3,
            name = "Pura Luhur Uluwatu",
            description = "Pura Hindu di tepi tebing setinggi 70 meter, terkenal dengan pertunjukan Kecak saat sunset.",
            latitude = -8.828437,
            longitude = 115.085044,
            imageResId = R.drawable.uluwatu
        ),
        Destination(
            id = 4,
            name = "Pura Tanah Lot",
            description = "Pura di atas batu karang di tengah laut, menjadi spot foto sunset paling ikonik di Bali.",
            latitude = -8.621226,
            longitude = 115.087142,
            imageResId = R.drawable.tanahlot
        ),
        Destination(
            id = 5,
            name = "Pura Besakih",
            description = "Pura terbesar dan tersuci di Bali, terletak di lereng Gunung Agung.",
            latitude = -8.374412,
            longitude = 115.450582,
            imageResId = R.drawable.besakih
        )
    )
}