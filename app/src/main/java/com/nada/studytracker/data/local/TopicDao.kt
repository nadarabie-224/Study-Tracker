package com.nada.studytracker.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TopicDao {

    @Query("SELECT * FROM topics")
    fun getAllTopics(): Flow<List<Topic>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTopic(topic: Topic)

    @Query("UPDATE topics SET isDone = NOT isDone WHERE id = :topicId")
    suspend fun toggleTopicDone(topicId: String)

    @Delete
    suspend fun deleteTopic(topic: Topic)
}
