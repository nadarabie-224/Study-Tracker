package com.nada.studytracker.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nada.studytracker.presentation.addScreen.AddTopicScreen
import com.nada.studytracker.presentation.theme.StudyTrackerTheme
import com.nada.studytracker.presentation.topicScreen.TopicListScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudyTrackerTheme {
                val viewModel: StudyViewModel = viewModel()
                val topics by viewModel.topics.collectAsStateWithLifecycle()

                var currentScreen by remember { mutableStateOf("home") }
                var selectedTopicId by remember { mutableStateOf<String?>(null) }

                when (currentScreen) {
                    "home" -> {
                        TopicListScreen(
                            topics = topics,
                            onAddClick = { currentScreen = "add" },
                            onTopicClick = { topic ->
                                selectedTopicId = topic.id
                                currentScreen = "details"
                            }
                        )
                    }

                    "add" -> {
                        AddTopicScreen(
                            onSaveClick = { title, note ->
                                viewModel.addTopic(title, note)
                            },
                            onBackClick = { currentScreen = "home" }
                        )
                    }

                    "details" -> {
                        val selectedTopic = topics.find { it.id == selectedTopicId }
                        TopicDetailsScreen(
                            topic = selectedTopic,
                            onToggleDoneClick = { id ->
                                viewModel.toggleTopicDone(id)
                            },
                            onDeleteClick = { topic ->
                                viewModel.deleteTopic(topic)
                            },
                            onBackClick = { currentScreen = "home" }
                        )
                    }
                }
            }
        }
    }
}
