package com.nada.studytracker.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "topics")
data class Topic(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val note: String = "",
    val isDone: Boolean = false
)