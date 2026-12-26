package com.nada.studytracker.presentation

object Routes {
    const val HOME = "home"
    const val ADD = "add"
    const val DETAILS = "details/{topicId}"

    fun detailsRoute(topicId: String) = "details/$topicId"
}
