package com.nada.studytracker

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class StudyViewModel : ViewModel() {

    private val _topics = MutableStateFlow(
        listOf(
            Topic(title = "Kotlin Basics", isDone = true),
            Topic(title = "Jetpack Compose UI", isDone = true),
            Topic(title = "LazyColumn Lists", isDone = false),
            Topic(title = "State & ViewModel", isDone = false)
        )
    )
    val topics: StateFlow<List<Topic>> = _topics.asStateFlow()

    fun addTopic(title: String, note: String) {
        val newTopic = Topic(title = title, note = note, isDone = false)
        _topics.update { currentList -> currentList + newTopic }
    }

    fun toggleTopicDone(topicToToggle: Topic) {
        _topics.update { currentList ->
            currentList.map { topic ->
                if (topic == topicToToggle) {
                    topic.copy(isDone = !topic.isDone)
                } else {
                    topic
                }
            }
        }
    }
}