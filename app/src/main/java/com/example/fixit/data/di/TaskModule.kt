package com.example.fixit.data.di

import android.content.Context
import androidx.room.Room
import com.example.fixit.data.db.AppDatabase
import com.example.fixit.data.db.TaskDao
import com.example.fixit.data.repository.TaskRepositoryImpl
import com.example.fixit.domain.repository.TaskRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object TaskModule {
    @Provides
    fun providesRoomDao(database: AppDatabase): TaskDao {
        return database.dao
    }

    @Singleton
    @Provides
    fun providesRoomDatabase(
        @ApplicationContext appContext: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            appContext.applicationContext,
            AppDatabase::class.java,
            "task_database"
        ).fallbackToDestructiveMigration().build()
    }
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindTaskRepository(
        impl: TaskRepositoryImpl
    ): TaskRepository
}