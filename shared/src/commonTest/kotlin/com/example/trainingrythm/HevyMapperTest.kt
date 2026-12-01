package com.example.trainingrythm

import com.example.trainingrythm.data.remote.WorkoutsPageDto
import com.example.trainingrythm.data.remote.hevyJson
import com.example.trainingrythm.data.remote.toWorkout
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import org.junit.Test
import kotlin.test.assertEquals

class HevyMapperTest {
    private val sampleJson = """
        {                                                                                                                                                                                                                         
            "page": 1,                                                                                                                                                                                                              
            "page_count": 1,                                                                                                                                                                                                        
            "workouts": [                                                                                                                                                                                                           
              {                                                                                                                                                                                                                     
                "id": "w1",                                                                                                                                                                                                         
                "title": "Legs",                                                                                                                                                                                                    
                "description": "",                                                                                                                                                                                                  
                "start_time": "2026-11-05T17:00:00Z",                                                                                                                                                                               
                "end_time": "2026-11-05T18:10:00Z",                                                                                                                                                                                 
                "exercises": [                                                                                                                                                                                                      
                  {                                                                                                                                                                                                                 
                    "index": 0,                                                                                                                                                                                                     
                    "title": "Romanian Deadlift (Dumbbell)",                                                                                                                                                                        
                    "exercise_template_id": "72CFFAD5",                                                                                                                                                                             
                    "sets": [                                                                                                                                                                                                       
                      { "index": 0, "type": "normal", "weight_kg": 14, "reps": 12,                                                                                                                                                  
                        "distance_meters": null, "duration_seconds": null, "rpe": null }                                                                                                                                            
                    ]                                                                                                                                                                                                               
                  }                                                                                                                                                                                                                 
                ]                                                                                                                                                                                                                   
              }                                                                                                                                                                                                                     
            ]
        }
    """.trimIndent()

    @Test
    fun parsesHevyWorkoutPage() {
        val page = hevyJson.decodeFromString<WorkoutsPageDto>(sampleJson)
        assertEquals(
            expected = 1,
            actual = page.pageCount
        )

        val workout = page.workouts.first().toWorkout(TimeZone.UTC)
        assertEquals(
            expected = "Legs",
            actual = workout.title
        )
        assertEquals(
            expected = LocalDateTime(2026, 11, 5, 17, 0),
            actual = workout.startTime
        )

        val set = workout.exercises.first().sets.first()
        assertEquals(
            expected = 14.0,
            actual = set.weightKg
        )
        assertEquals(
            expected = 12,
            actual = set.reps
        )
    }
}