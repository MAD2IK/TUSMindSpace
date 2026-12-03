package com.deepudinesh.tusmindspace.data

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface ProfileDao {
    @Query("SELECT * FROM profile WHERE id = 0")
    suspend fun get(): Profile?

    @Upsert
    suspend fun save(profile: Profile)
}
