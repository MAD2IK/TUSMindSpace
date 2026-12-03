package com.deepudinesh.tusmindspace.data

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface AppStateDao {
    @Query("SELECT * FROM app_state WHERE id = 0")
    fun observe(): Flow<AppState?>

    @Query("SELECT * FROM app_state WHERE id = 0")
    suspend fun get(): AppState?

    @Upsert
    suspend fun save(state: AppState)
}
