package com.example.mynotes.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.mynotes.domain.ContentItem
import com.example.mynotes.domain.Notes
import kotlinx.coroutines.flow.Flow

@Dao
interface NotesDao {

    // SELECT - посмотреть данные,
    // WHERE - отфильтровать нужное,
    // ORDER BY - отсортировать,
    // INSERT - добавить,
    // UPDATE - изменить,
    // DELETE - удалить,
    // DESC - сортировка по убыванию
    // FROM - из какой таблицы,
    // * - означает, что мы хотим получить все колонки из таблицы
    // AND - и, OR - или, LIKE - совпадение по шаблону

    // %' || :query || '%' — это формирование того самого шаблона для поиска.
    //    :query — это переменная (аргумент), которую ты передаешь в функцию из своего кода.
    //    Например, слово "покупки". Двоеточие указывает, что это именно переменная, а не просто текст.

    //    % — это специальный символ в SQL, который означает «любое количество любых символов» (даже ноль символов).
    //    || — это знак склейки (конкатенации) строк в SQLite.
    //
    //    В итоге, если переменная :query равна кот, база данных склеит это в строку '%кот%'.
    //    Это значит: найти заголовки, где слово «кот» может быть в начале, в середине или в конце


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addNote(noteDbModel: NoteDbModel)

    @Query("SELECT * FROM notes ORDER BY upDateTime DESC")
    fun getAllNote () : Flow<List<NoteDbModel>>

    @Query("DELETE FROM notes WHERE id = :id")
    suspend fun deleteNote (id : Int)

    @Query("SELECT * FROM notes WHERE id =:id")
    suspend fun getNote (id: Int)  : NoteDbModel?

    @Query("SELECT * FROM notes WHERE title LIKE  '%' || :search || '%' ")
    fun searchNote(search : String) : Flow <List<NoteDbModel>>

    @Query("UPDATE notes SET isPinned = NOT isPinned WHERE id =:noteId")
    suspend fun switchPinnedStatus(noteId : Int)

    @Update(onConflict = OnConflictStrategy.REPLACE)
    suspend fun editNote(NoteDbModel: NoteDbModel)
}