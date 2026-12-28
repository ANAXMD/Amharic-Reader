package com.birhane.medihaft.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * DAO for reading and writing book notes.
 */
@Dao
interface NoteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(note: NoteEntity)

    @Query("SELECT * FROM notes WHERE bookId = :bookId")
    suspend fun getNoteByBookId(bookId: Int): NoteEntity?

    @Query("SELECT * FROM notes WHERE bookId = :bookId")
    fun getNoteFlowByBookId(bookId: Int): Flow<NoteEntity?>

    @Query("SELECT * FROM notes ORDER BY timestamp DESC")
    fun getAllNotes(): Flow<List<NoteEntity>>

    @Query("DELETE FROM notes WHERE bookId = :bookId")
    suspend fun deleteNoteByBookId(bookId: Int)
}
