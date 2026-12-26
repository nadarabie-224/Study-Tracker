package com.nada.studytracker.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.dropUnlessResumed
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
                    startDestination = Routes.HOME
                ) {
                    composable(Routes.HOME) {
                        TopicListScreen(
                            topics = topics,
                            onAddClick = {
                                navController.navigate(Routes.ADD)
                            },
                            onTopicClick = { topic ->
                                navController.navigate(Routes.detailsRoute(topic.id))
                            }
                        )
                    }

                    composable(Routes.ADD) {
                        val navigateBack = dropUnlessResumed {
                            navController.popBackStack()
                        }
                        AddTopicScreen(
                            onSaveClick = { title, note ->
                                viewModel.addTopic(title, note)
                                navigateBack()
                            },
                            onBackClick = navigateBack
                        )
                    }

                    composable(
                        route = Routes.DETAILS,
                        arguments = listOf(
                            navArgument("topicId") { type = NavType.StringType }
                        )
                    ) { backStackEntry ->
                        val topicId = backStackEntry.arguments?.getString("topicId")
                        val selectedTopic = topics.find { it.id == topicId }
                        val navigateBack = dropUnlessResumed {
                            navController.popBackStack()
                        }

                        TopicDetailsScreen(
                            topic = selectedTopic,
                            onToggleDoneClick = { id ->
                                viewModel.toggleTopicDone(id)
                            },
                            onDeleteClick = { topic ->
                                viewModel.deleteTopic(topic)
                                navigateBack()
                            },
                            onBackClick = navigateBack
                        )
                    }
                }
            }
        }
    }
}
