package com.nada.studytracker.presentation

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.nada.studytracker.data.local.StudyDatabase
import com.nada.studytracker.data.local.Topic
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class StudyViewModel(application: Application) : AndroidViewModel(application) {

    private val topicDao = StudyDatabase.getDatabase(application).topicDao()

    val topics: StateFlow<List<Topic>> = topicDao.getAllTopics().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addTopic(title: String, note: String) {
        viewModelScope.launch {
            topicDao.insertTopic(Topic(title = title, note = note))
        }
    }

    fun toggleTopicDone(topicId: String) {
        viewModelScope.launch {
            topicDao.toggleTopicDone(topicId)
        }
    }

    fun deleteTopic(topic: Topic) {
        viewModelScope.launch {
            topicDao.deleteTopic(topic)
        }
    }
}
