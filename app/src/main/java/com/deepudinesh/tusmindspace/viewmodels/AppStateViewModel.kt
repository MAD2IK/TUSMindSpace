package com.deepudinesh.tusmindspace.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.deepudinesh.tusmindspace.data.AppState
import com.deepudinesh.tusmindspace.data.TUSMindSpaceDatabase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AppStateViewModel(app: Application) : AndroidViewModel(app) {

    private val appStateDao = TUSMindSpaceDatabase.getDatabase(app).appStateDao()

    val appState: StateFlow<AppState?> = appStateDao.observe()
        .map { it ?: AppState() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun setSignedIn() = update { it.copy(signedIn = true) }

    fun setTutorialSeen() = update { it.copy(tutorialSeen = true) }

    fun setJournalIntroSeen() = update { it.copy(journalIntroSeen = true) }

    private fun update(change: (AppState) -> AppState) {
        viewModelScope.launch {
            appStateDao.save(change(appStateDao.get() ?: AppState()))
        }
    }
}
