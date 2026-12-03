package com.deepudinesh.tusmindspace.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reminder")
data class Reminder(
    @PrimaryKey
    val id: Int = 0,
    val enabled: Boolean = false,
    val hour: Int = 20,
    val minute: Int = 0
)
