package com.deepudinesh.tusmindspace.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.deepudinesh.tusmindspace.data.Profile
import com.deepudinesh.tusmindspace.data.TUSMindSpaceDatabase
import kotlinx.coroutines.launch

class ProfileViewModel(app: Application) : AndroidViewModel(app) {

    private val profileDao = TUSMindSpaceDatabase.getDatabase(app).profileDao()

    suspend fun load(): Profile = profileDao.get() ?: Profile()

    fun save(name: String, course: String, year: String) {
        viewModelScope.launch {
            profileDao.save(Profile(name = name, course = course, year = year))
        }
    }

    fun saveName(name: String, onSaved: () -> Unit) {
        viewModelScope.launch {
            profileDao.save(load().copy(name = name))
            onSaved()
        }
    }
}
