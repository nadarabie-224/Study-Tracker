package com.nada.studytracker

data class Topic(
    val title: String,
    val note: String = "",
    val isDone: Boolean = false
)