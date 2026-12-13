package com.example.mynotes.domain

data class Notes(
    val title : String,
    val content : List <ContentItem>,
    val isPinned : Boolean,
    val upDateTime : Long
)
