package com.earth.testomania.driving_licence

import com.earth.testomania.driving_licence.data.DrivingLicenceQuestionDto
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class DrivingLicenceDataTest {

    private val questions: List<DrivingLicenceQuestionDto> by lazy {
        val type = Types.newParameterizedType(List::class.java, DrivingLicenceQuestionDto::class.java)
        Moshi.Builder().addLast(KotlinJsonAdapterFactory()).build()
            .adapter<List<DrivingLicenceQuestionDto>>(type)
            .fromJson(File("src/main/res/raw/driving_licence_tests.json").readText())!!
    }

    @Test
    fun everyQuestionHasExactlyOneCorrectAnswer() {
        assertTrue(questions.isNotEmpty())
        questions.forEach { q ->
            assertEquals("question ${q.id}", 1, q.answers.count { it.answerNumbering == q.rightAnswer })
        }
    }

    @Test
    fun everyReferencedImageIsBundled() {
        questions.mapNotNull { it.imageId }.forEach {
            assertTrue("missing image $it", File("src/main/assets/driving_licence/images/$it.jpg").length() > 0)
        }
    }
}
