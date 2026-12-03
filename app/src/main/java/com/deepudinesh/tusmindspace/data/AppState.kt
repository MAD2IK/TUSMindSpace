package com.deepudinesh.tusmindspace.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "app_state")
data class AppState(
    @PrimaryKey
    val id: Int = 0,
    val signedIn: Boolean = false,
    val tutorialSeen: Boolean = false,
    val journalIntroSeen: Boolean = false
)
