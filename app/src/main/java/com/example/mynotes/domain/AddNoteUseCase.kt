package com.example.mynotes.domain

import javax.inject.Inject

class AddNoteUseCase @Inject constructor(
    private val repository: NotesRepository
){
    suspend operator fun invoke (
        title : String,
        content : List<ContentItem>,
        isPinned : Boolean,
        upDateTime : Long
        ){
        repository.addNotes(title, content, isPinned, upDateTime)
    }
}