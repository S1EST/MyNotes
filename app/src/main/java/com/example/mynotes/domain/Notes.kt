package com.example.mynotes.domain

data class Notes(
    val title : String,
    val content : ContentItem,
    val isPinned : Boolean,
    val upDateTime : Long
)
