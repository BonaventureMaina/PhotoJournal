package com.bonaventure.photojournal.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "journal_entries")
data class JournalEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val body: String,
    val imagePath: String,
    val timestamp: Long = System.currentTimeMillis()
)
