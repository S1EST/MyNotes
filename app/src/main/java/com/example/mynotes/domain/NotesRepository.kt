package com.example.mynotes.domain

import kotlinx.coroutines.flow.Flow

interface NotesRepository {
    fun addNotes (
        title : String,
        content : String,
        isPinned : Boolean,
        upDateTime : Int
    )

    fun deleteNotes(idNotes : Int)

    fun searchNotes(search : String) : Flow <List<Notes>>
}