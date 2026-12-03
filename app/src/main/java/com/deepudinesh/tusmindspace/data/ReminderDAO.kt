package com.deepudinesh.tusmindspace.data

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface ReminderDao {
    @Query("SELECT * FROM reminder WHERE id = 0")
    fun observe(): Flow<Reminder?>

    @Query("SELECT * FROM reminder WHERE id = 0")
    suspend fun get(): Reminder?

    @Upsert
    suspend fun save(reminder: Reminder)
}
