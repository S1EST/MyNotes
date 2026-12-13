package com.example.mynotes.domain

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetNoteUseCase @Inject constructor(
    private val repository: NotesRepository
){
    suspend operator fun invoke (id : Int) : Notes {
        return repository.getNote(id)
    }
}