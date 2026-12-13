package com.example.mynotes.domain

import javax.inject.Inject

class DeleteNoteUseCase @Inject constructor(
    private val repository: NotesRepository
) {
    suspend operator fun invoke (idNotes : Int){
        repository.deleteNotes(idNotes)
    }
}