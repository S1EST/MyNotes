package com.example.mynotes.domain

import kotlinx.coroutines.flow.Flow

interface NotesRepository {
    suspend fun addNotes (
        title : String,
        content : List <ContentItem>,
        isPinned : Boolean,
        upDateTime : Long
    )

   suspend fun deleteNotes(idNotes : Int)

   fun searchNotes(search : String) : Flow <List<Notes>>

   suspend fun editNotes(notes: Notes)

   suspend fun switchStatusNotes (noteId : Int)

    fun getAllNote () : Flow <List<Notes>>


}