package com.example.mynotes.domain

import javax.inject.Inject

class SwitchNoteUseCase @Inject constructor(
    private val repository: NotesRepository
){
    suspend operator fun invoke (noteId : Int){
        repository.switchStatusNotes(noteId)
    }
}