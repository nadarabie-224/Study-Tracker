package com.nada.studytracker.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.nada.studytracker.uils.Constant

@Database(
    entities = [Topic::class],
    version = 2,
    exportSchema = false
)
abstract class StudyDatabase : RoomDatabase() {

    abstract fun topicDao(): TopicDao

    companion object {
        @Volatile
        private var INSTANCE: StudyDatabase? = null

        fun getDatabase(context: Context): StudyDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context = context.applicationContext,
                    klass = StudyDatabase::class.java,
                    name = Constant.DATABASE_NAME
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}