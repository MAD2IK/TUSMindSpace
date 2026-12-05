package com.deepudinesh.tusmindspace.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [Quote::class, MeditationSession::class, CheckIn::class, JournalEntry::class, CampusEvent::class, CampusService::class, Profile::class, AppState::class, Reminder::class],
    version = 10,
    exportSchema = false
)
abstract class TUSMindSpaceDatabase : RoomDatabase() {
    abstract fun quoteDao(): QuoteDao
    abstract fun meditationSessionDao(): MeditationSessionDao
    abstract fun checkInDao(): CheckInDao
    abstract fun journalEntryDao(): JournalEntryDao
    abstract fun campusEventDao(): CampusEventDao
    abstract fun campusServiceDao(): CampusServiceDao
    abstract fun profileDao(): ProfileDao
    abstract fun appStateDao(): AppStateDao
    abstract fun reminderDao(): ReminderDao
    companion object {
        @Volatile
        private var Instance: TUSMindSpaceDatabase? = null

        private val MIGRATION_9_10 = object : Migration(9, 10) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE quotes ADD COLUMN mood INTEGER NOT NULL DEFAULT 3")
            }
        }

        fun getDatabase(context: Context): TUSMindSpaceDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context.applicationContext, TUSMindSpaceDatabase::class.java, "tusmindspace_database")
                    .addMigrations(MIGRATION_9_10)
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { Instance = it }
            }
        }


    }
}