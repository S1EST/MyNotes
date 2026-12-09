package com.example.mynotes.domain

data class Notes(
    val title : String,
    val content : String,
    val isPinned : Boolean,
    val upDateTime : Long
)
