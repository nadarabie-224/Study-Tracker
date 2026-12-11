package com.nada.studytracker.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nada.studytracker.data.local.Topic
import com.nada.studytracker.presentation.addScreen.AddTopicScreen
import com.nada.studytracker.presentation.topicScreen.TopicListScreen
import com.nada.studytracker.presentation.theme.StudyTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudyTrackerTheme {
                val viewModel: StudyViewModel = viewModel()
                val topics: List<Topic> by viewModel.topics.collectAsStateWithLifecycle()

                Scaffold(modifier = Modifier.Companion.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.Companion.padding(innerPadding)) {
                        AddTopicScreen(
                            onSaveClick = { title, note ->
                                viewModel.addTopic(title, note)
                            }
                        )
                        TopicListScreen(
                            topics = topics,
                            modifier = Modifier.Companion.weight(1f)
                        )
                    }
                }
            }
        }
    }
}