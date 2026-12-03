package com.deepudinesh.tusmindspace.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.deepudinesh.tusmindspace.data.Reminder
import com.deepudinesh.tusmindspace.data.TUSMindSpaceDatabase
import com.deepudinesh.tusmindspace.notifications.ReminderScheduler
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ReminderViewModel(private val app: Application) : AndroidViewModel(app) {

    private val reminderDao = TUSMindSpaceDatabase.getDatabase(app).reminderDao()

    val reminder: StateFlow<Reminder> = reminderDao.observe()
        .map { it ?: Reminder() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), Reminder())

    fun save(enabled: Boolean, hour: Int, minute: Int) {
        if (enabled) ReminderScheduler.schedule(app, hour, minute) else ReminderScheduler.cancel(app)
        viewModelScope.launch {
            reminderDao.save(Reminder(enabled = enabled, hour = hour, minute = minute))
        }
    }
}
