package com.earth.testomania.driving_licence.data

import android.content.Context
import com.earth.testomania.R
import com.earth.testomania.common.model.Answer
import com.earth.testomania.common.model.Quiz
import com.earth.testomania.driving_licence.domain.DrivingLicenceRepo
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/** Questions live in res/raw, pictures in assets/driving_licence/images/<imageId>.jpg */
private const val IMAGES_URI = "file:///android_asset/driving_licence/images"

@Singleton
class DrivingLicenceRepoImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val moshi: Moshi,
    private val dispatcher: CoroutineDispatcher,
) : DrivingLicenceRepo {

    private val mutex = Mutex()
    private var cache: List<Quiz>? = null

    override suspend fun getRandomQuizzes(count: Int): List<Quiz> =
        loadAll().shuffled().take(count)

    private suspend fun loadAll(): List<Quiz> = mutex.withLock {
        cache ?: withContext(dispatcher) {
            val type = Types.newParameterizedType(
                List::class.java,
                DrivingLicenceQuestionDto::class.java
            )
            val json = context.resources.openRawResource(R.raw.driving_licence_tests)
                .bufferedReader().use { it.readText() }
            moshi.adapter<List<DrivingLicenceQuestionDto>>(type).fromJson(json).orEmpty()
                .map { it.toQuiz() }
        }.also { cache = it }
    }

    private fun DrivingLicenceQuestionDto.toQuiz() = Quiz(
        id = id,
        point = 1.0,
        question = question.trim(),
        image = imageId?.let { "$IMAGES_URI/$it.jpg" }.orEmpty(),
        explanation = explanation?.trim().orEmpty(),
        category = DRIVING_LICENCE_CATEGORY,
        showCategoryIllustration = false,
        answers = answers.sortedBy { it.answerNumbering }.map {
            Answer(
                tag = it.answerNumbering.toString(),
                text = it.answer.trim(),
                image = null,
                isCorrect = it.answerNumbering == rightAnswer,
            )
        },
    )

    companion object {
        const val DRIVING_LICENCE_CATEGORY = "Driving licence"
    }
}
