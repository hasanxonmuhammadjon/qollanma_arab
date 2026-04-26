package com.example.qollanma.data

import kotlinx.serialization.Serializable

@Serializable
data class TopicSummary(
    val id: Int,
    val title: String,
    val arabic: String = "",
    val description: String = "",
    val file: String
)

@Serializable
data class TopicsIndex(
    val topics: List<TopicSummary>
)

@Serializable
data class VocabItem(
    val uz: String,
    val ar: String,
    val audio: String = ""
)

@Serializable
data class Topic(
    val id: Int,
    val title: String,
    val arabic: String = "",
    val description: String = "",
    val theory: String = "",
    val vocab: List<VocabItem> = emptyList()
)

@Serializable
data class ExerciseCategory(
    val id: String,
    val title: String,
    val count: Int,
    val icon: String,
    val color: String
)

@Serializable
data class ExercisesIndex(
    val categories: List<ExerciseCategory>
)

@Serializable
data class Exercise(
    val id: Int,
    val type: String,
    val question: String,
    val answer: String,
    val options: List<String> = emptyList(),
    val hint: String = "",
    val audio: String = ""
)

@Serializable
data class ExerciseSet(
    val category: String,
    val title: String,
    val exercises: List<Exercise>
)

@Serializable
data class AudioLesson(
    val id: Int,
    val title: String,
    val durationMin: Int,
    val file: String
)

@Serializable
data class AudioIndex(
    val lessons: List<AudioLesson>
)

@Serializable
data class Reference(
    val id: Int,
    val text: String
)

@Serializable
data class ReferencesIndex(
    val items: List<Reference>
)

@Serializable
data class AboutContent(
    val title: String,
    val author: String,
    val org: String,
    val sections: List<AboutSection>
)

@Serializable
data class AboutSection(
    val heading: String,
    val body: String
)

@Serializable
data class RatingItem(
    val rank: Int,
    val name: String,
    val score: Int
)
