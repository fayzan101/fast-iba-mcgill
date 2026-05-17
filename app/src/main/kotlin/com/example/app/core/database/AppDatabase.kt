package com.example.app.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.app.data.local.dao.ExampleDao
import com.example.app.data.local.entity.ExampleEntity

@Database(
    entities = [ExampleEntity::class],
    version = 1,
    exportSchema = true,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun exampleDao(): ExampleDao
}
