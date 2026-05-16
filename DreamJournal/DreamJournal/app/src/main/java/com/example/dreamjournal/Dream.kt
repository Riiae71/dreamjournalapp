package com.example.dreamjournal

// A data class is a simple container for holding data
// Kotlin auto-generates equals(), toString(), copy() for us
data class Dream(
    val id: String,          // unique ID using timestamp
    val title: String,       // dream title
    val text: String,        // full dream description
    val symbols: String,     // comma-separated symbols found
    val date: String         // date string e.g. "14 May 2026"
)