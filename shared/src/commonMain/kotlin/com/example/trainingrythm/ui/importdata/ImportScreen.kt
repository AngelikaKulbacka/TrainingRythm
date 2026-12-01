package com.example.trainingrythm.ui.importdata

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.trainingrythm.model.Exercise
import com.example.trainingrythm.model.Workout
import com.example.trainingrythm.ui.components.AppCard
import com.example.trainingrythm.ui.theme.ThemePreview
import kotlinx.datetime.LocalDateTime

@Composable
fun ImportScreen(
    viewModel: ImportViewModel,
) {
    val state by viewModel.state.collectAsState()
    ImportContent(
        state = state,
        onSyncClick = viewModel::syncHevy
    )
}

@Composable
fun ImportContent(
    state: ImportUiState,
    onSyncClick: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Import",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            AppCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Hevy workouts",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Downloads all workouts from Hevy.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(16.dp))

                val isLoading = state is ImportUiState.Loading
                Button(
                    onClick = onSyncClick,
                    enabled = !isLoading,
                    shape = RoundedCornerShape(50),
                    contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp)
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp
                        )
                    } else {
                        Text(
                            text = "Sync now",
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                when (state) {
                    is ImportUiState.Success -> {
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Found ${state.workouts.size} workouts",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    is ImportUiState.Error -> {
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = state.message,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                    else -> Unit
                }
            }
        }

        if (state is ImportUiState.Success) {
            items(state.workouts, key = { it.id }) { workout ->
                WorkoutRow(workout)
            }
        }
    }
}

@Composable
fun WorkoutRow(workout: Workout) {
    AppCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = workout.title,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "${workout.exercises.size} exercises",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = workout.startTime.date.toString(),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private val previewWorkouts = listOf(
    Workout(
        id = "1",
        title = "Legs",
        startTime = LocalDateTime(2026, 11, 7, 17, 0),
        endTime = LocalDateTime(2026, 11, 7, 18, 10),
        exercises = listOf(
            Exercise(
                id = "t1",
                title = "Romanian Deadlift (Dumbbell)",
                sets = emptyList()
            )
        )
    ),
    Workout(
        id = "2",
        title = "Upper body",
        startTime = LocalDateTime(2026, 11, 5, 17, 0),
        endTime = LocalDateTime(2026, 11, 5, 18, 0),
        exercises = emptyList()
    )
)

@Preview
@Composable
fun ImportIdlePreview() {
    ThemePreview {
        ImportContent(
            state = ImportUiState.Idle,
            onSyncClick = {}
        )
    }
}

@Preview
@Composable
fun ImportLoadingPreview() {
    ThemePreview {
        ImportContent(
            state = ImportUiState.Loading,
            onSyncClick = {}
        )
    }
}

@Preview
@Composable
fun ImportSuccessPreview() {
    ThemePreview {
        ImportContent(
            state = ImportUiState.Success(previewWorkouts),
            onSyncClick = {}
        )
    }
}

@Preview
@Composable
fun ImportErrorPreview() {
    ThemePreview {
        ImportContent(
            state = ImportUiState.Error("Client request invalid: 401 Unauthorized"),
            onSyncClick = {}
        )
    }
}