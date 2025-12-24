package com.example.fixit.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.fixit.data.entity.TaskEntity

@Database(
    entities = [TaskEntity::class],
    version = 2,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract val dao: TaskDao

    companion object {
        const val DATABASE_NAME = "task_db"
    }
}