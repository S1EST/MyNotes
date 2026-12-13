package com.example.mynotes.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.mynotes.domain.ContentItem

@Entity (tableName = "notes")
data class NoteDbModel(
    @PrimaryKey (autoGenerate = true)
    val id : String,
    val content : List<ContentItem>,
    val title : String,
    val isPinned : Boolean,
    val upDateTime : Long
)