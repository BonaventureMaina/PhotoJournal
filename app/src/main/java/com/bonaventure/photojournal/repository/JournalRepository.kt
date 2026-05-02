package com.bonaventure.photojournal.repository

import com.bonaventure.photojournal.data.local.JournalDao
import com.bonaventure.photojournal.data.local.JournalEntry
import kotlinx.coroutines.flow.Flow

class JournalRepository(private val dao: JournalDao) {

    val allEntries: Flow<List<JournalEntry>> = dao.getAllEntries()

    suspend fun insertEntry(entry: JournalEntry) {
        dao.insertEntry(entry)
    }

    suspend fun deleteEntry(entry: JournalEntry) {
        dao.deleteEntry(entry)
    }

    suspend fun getEntryById(id: Int): JournalEntry? {
        return dao.getEntryById(id)
    }
}
