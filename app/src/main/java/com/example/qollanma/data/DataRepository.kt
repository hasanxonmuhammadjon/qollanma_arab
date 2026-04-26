package com.example.qollanma.data

import android.content.Context
import kotlinx.serialization.json.Json

class DataRepository(private val context: Context) {

    private val json = Json {
        ignoreUnknownKeys = true
        prettyPrint = true
    }

    fun loadTopicsIndex(): TopicsIndex =
        decode("topics.json", TopicsIndex.serializer())

    fun loadTopic(file: String): Topic =
        decode(file, Topic.serializer())

    fun loadExercisesIndex(): ExercisesIndex =
        decode("exercises.json", ExercisesIndex.serializer())

    fun loadExerciseSet(categoryId: String): ExerciseSet =
        decode("exercises_$categoryId.json", ExerciseSet.serializer())

    fun loadAudioIndex(): AudioIndex =
        decode("audio.json", AudioIndex.serializer())

    fun loadReferences(): ReferencesIndex =
        decode("references.json", ReferencesIndex.serializer())

    fun loadAbout(): AboutContent =
        decode("about.json", AboutContent.serializer())

    private fun <T> decode(path: String, deserializer: kotlinx.serialization.KSerializer<T>): T {
        val text = context.assets.open(path).bufferedReader().use { it.readText() }
        return json.decodeFromString(deserializer, text)
    }
}
