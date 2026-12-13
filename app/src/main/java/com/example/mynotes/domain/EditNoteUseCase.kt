package com.example.mynotes.domain

import javax.inject.Inject

class EditNoteUseCase @Inject constructor(
    private val repository: NotesRepository
) {
    suspend operator fun invoke (notes: Notes){
        repository.editNotes(notes)
    }
}