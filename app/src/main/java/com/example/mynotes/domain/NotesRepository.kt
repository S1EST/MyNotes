package com.example.mynotes.domain

import kotlinx.coroutines.flow.Flow

interface NotesRepository {
    suspend fun addNotes (
        title : String,
        content : String,
        isPinned : Boolean,
        upDateTime : Int  // исправить на Long
    )

   suspend fun deleteNotes(idNotes : Int)

   fun searchNotes(search : String) : Flow <List<Notes>>

   suspend fun editNotes(notes: Notes)

   suspend fun switchStatusNotes (isPinned: Boolean)

    fun gelAllNote () : Flow <List<Notes>>


}