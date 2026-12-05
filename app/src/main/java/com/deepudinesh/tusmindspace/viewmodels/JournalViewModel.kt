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
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private val defaultQuotes = listOf(
    Quote(text = "You don't have to see the whole staircase, just take the first step.", author = "Martin Luther King Jr.", mood = 1),
    Quote(text = "Breathe. You're going to be okay.", author = "Unknown", mood = 1),
    Quote(text = "Be gentle with yourself. You're doing the best you can.", author = "Unknown", mood = 1),
    Quote(text = "Almost everything will work again if you unplug it for a few minutes, including you.", author = "Anne Lamott", mood = 2),
    Quote(text = "Rest is not idleness.", author = "John Lubbock", mood = 2),
    Quote(text = "What you think, you become.", author = "Buddha", mood = 3),
)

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

    val quotes: StateFlow<List<Quote>> = quoteDao.getAllQuotes()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        viewModelScope.launch {
            if (quoteDao.count() == 0) quoteDao.insertAll(defaultQuotes)
        }
        QuoteRemote.fetch { remote ->
            if (remote.isNotEmpty()) viewModelScope.launch { quoteDao.replaceAll(remote) }
        }
    }
}