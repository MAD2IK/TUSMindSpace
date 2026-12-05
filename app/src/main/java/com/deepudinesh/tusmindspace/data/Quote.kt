package com.deepudinesh.tusmindspace.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quotes")
data class Quote(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val text: String,
    val author: String,
    @ColumnInfo(defaultValue = "3")
    val mood: Int = 3
)
