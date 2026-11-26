package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        CartItemEntity::class,
        WishlistItemEntity::class,
        PilotOrderEntity::class,
        ApplicationSubmissionEntity::class,
    ],
    version = 1,
    exportSchema = false,
)
abstract class PihuDatabase : RoomDatabase() {
    abstract fun pihuDao(): PihuDao

    companion object {
        @Volatile
        private var INSTANCE: PihuDatabase? = null

        fun getInstance(context: Context): PihuDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    PihuDatabase::class.java,
                    "pihu_local_db",
                ).build().also { INSTANCE = it }
            }
        }
    }
}
