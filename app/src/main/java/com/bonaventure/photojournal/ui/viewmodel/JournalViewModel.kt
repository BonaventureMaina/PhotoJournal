package com.bonaventure.photojournal.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.bonaventure.photojournal.data.local.JournalDatabase
import com.bonaventure.photojournal.data.local.JournalEntry
import com.bonaventure.photojournal.repository.JournalRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class JournalViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: JournalRepository

    val entries: StateFlow<List<JournalEntry>>

    init {
        val dao = JournalDatabase.getDatabase(application).journalDao()
        repository = JournalRepository(dao)
        entries = repository.allEntries.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    fun insertEntry(entry: JournalEntry) {
        viewModelScope.launch {
            repository.insertEntry(entry)
        }
    }

    fun deleteEntry(entry: JournalEntry) {
        viewModelScope.launch {
            repository.deleteEntry(entry)
        }
    }
}
