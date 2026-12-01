package com.example.trainingrythm.data.remote

import com.example.trainingrythm.model.Exercise
import com.example.trainingrythm.model.ExerciseSet
import com.example.trainingrythm.model.Workout
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

fun WorkoutDto.toWorkout(timeZone: TimeZone = TimeZone.currentSystemDefault()) = Workout(
    id = id,
    title = title ?: "Workout",
    startTime = parseHevyTime(startTime, timeZone),
    endTime = parseHevyTime(endTime, timeZone),
    exercises = exercises.map { it.toExercise() }
)


@OptIn(ExperimentalTime::class)
private fun parseHevyTime(value: String, timeZone: TimeZone): LocalDateTime =
    Instant.parse(value).toLocalDateTime(timeZone)

private fun SetDto.toExerciseSet() = ExerciseSet(
    weightKg = weightKg,
    reps = reps,
    durationSeconds = durationSeconds?.toInt(),
    distanceMeters = distanceMeters?.toInt()
)

private fun ExerciseDto.toExercise() = Exercise(
    id = exerciseTemplateId,
    title = title,
    sets = sets.map { it.toExerciseSet() }
)