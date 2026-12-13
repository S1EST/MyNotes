package com.example.mynotes.domain

import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class SearchNoteUseCase @Inject constructor(
    private val repository: NotesRepository
) {
    operator fun invoke(search : String) : Flow <List<Notes>>{
       return repository.searchNotes(search)
    }
}