package com.example.mynotes.domain

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllNoteUseCase @Inject constructor (
    private val repository : NotesRepository
) {
    operator fun invoke (notes: Notes): Flow <List <Notes>>{
        return repository.getAllNote()
    }
}