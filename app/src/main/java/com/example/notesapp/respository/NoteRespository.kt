package com.example.notesapp.respository

import androidx.lifecycle.LiveData
import com.example.notesapp.data.Note
import com.example.notesapp.data.NoteDAO

class NoteRepository(private val noteDao: NoteDAO) {
    val allNotes: LiveData<List<Note>> = noteDao.getAllNotes()

    suspend fun insert(note: Note) = noteDao.insert(note)
    suspend fun delete(note: Note) = noteDao.delete(note)
}