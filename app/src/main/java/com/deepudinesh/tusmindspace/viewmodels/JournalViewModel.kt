package com.deepudinesh.tusmindspace.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.deepudinesh.tusmindspace.data.JournalEntry
import com.deepudinesh.tusmindspace.data.Quote
import com.deepudinesh.tusmindspace.data.QuoteRemote
import com.deepudinesh.tusmindspace.data.TUSMindSpaceDatabase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class JournalViewModel(app: Application) : AndroidViewModel(app) {

    private val journalDao = TUSMindSpaceDatabase.getDatabase(app).journalEntryDao()

    val entries: StateFlow<List<JournalEntry>> = journalDao.getAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun entry(id: Int): Flow<JournalEntry?> = journalDao.getById(id)

    fun saveEntry(quote: Quote?, message: String) = viewModelScope.launch {
        journalDao.insert(
            JournalEntry(
                quoteText = quote?.text.orEmpty(),
                quoteAuthor = quote?.author.orEmpty(),
                message = message.trim()
            )
        )
    }

    fun updateEntry(entry: JournalEntry, message: String) = viewModelScope.launch {
        journalDao.update(entry.copy(message = message.trim()))
    }

    fun deleteEntry(entry: JournalEntry) = viewModelScope.launch {
        journalDao.delete(entry)
    }

    private val quoteDao = TUSMindSpaceDatabase.getDatabase(app).quoteDao()
    private val checkInDao = TUSMindSpaceDatabase.getDatabase(app).checkInDao()

    val quotes: StateFlow<List<Quote>> = combine(quoteDao.getAllQuotes(), checkInDao.getAll()) { all, checkIns ->
        val today = dayNumber(System.currentTimeMillis())
        val mood = checkIns.firstOrNull { dayNumber(it.createdAt) == today }?.mood
        all.filter { it.mood == mood }.ifEmpty { all }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        QuoteRemote.fetch { remote ->
            if (remote.isNotEmpty()) viewModelScope.launch { quoteDao.replaceAll(remote) }
        }
    }
}
