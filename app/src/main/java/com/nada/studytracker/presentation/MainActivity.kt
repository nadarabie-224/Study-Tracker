package com.nada.studytracker.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.nada.studytracker.presentation.addScreen.AddTopicScreen
import com.nada.studytracker.presentation.theme.StudyTrackerTheme
import com.nada.studytracker.presentation.topicScreen.TopicListScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudyTrackerTheme {
                val navController = rememberNavController()
                val viewModel: StudyViewModel = viewModel()
                val topics by viewModel.topics.collectAsStateWithLifecycle()

                NavHost(
                    navController = navController,
                    startDestination = "home"
                ) {
                    composable("home") {
                        TopicListScreen(
                            topics = topics,
                            onAddClick = {
                                navController.navigate("add")
                            },
                            onTopicClick = { topic ->
                                navController.navigate("details/${topic.id}")
                            }
                        )
                    }

                    composable("add") {
                        AddTopicScreen(
                            onSaveClick = { title, note ->
                                viewModel.addTopic(title, note)
                            },
                            onBackClick = {
                                navController.popBackStack()
                            }
                        )
                    }

                    composable(
                        route = "details/{topicId}",
                        arguments = listOf(
                            navArgument("topicId") { type = NavType.StringType }
                        )
                    ) { backStackEntry ->
                        val topicId = backStackEntry.arguments?.getString("topicId")
                        val selectedTopic = topics.find { it.id == topicId }

                        TopicDetailsScreen(
                            topic = selectedTopic,
                            onToggleDoneClick = { id ->
                                viewModel.toggleTopicDone(id)
                            },
                            onDeleteClick = { topic ->
                                viewModel.deleteTopic(topic)
                            },
                            onBackClick = {
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}
