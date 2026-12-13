package com.example.mynotes.domain

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetNoteUseCase @Inject constructor(
    private val repository: NotesRepository
){
     operator fun invoke () : Flow<List<Notes>> {
        return repository.getAllNote()
    }
}