package com.nada.studytracker

import java.util.UUID

data class Topic(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val note: String = "",
    val isDone: Boolean = false
)