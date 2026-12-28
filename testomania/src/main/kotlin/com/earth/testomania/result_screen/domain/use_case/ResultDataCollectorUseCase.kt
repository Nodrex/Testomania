package com.earth.testomania.result_screen.domain.use_case

import com.earth.testomania.R
import com.earth.testomania.common.model.QuizUIState
import com.earth.testomania.result_screen.domain.model.IncorrectlyAnsweredQuizModel
import com.earth.testomania.result_screen.domain.model.ResultData

class ResultDataCollectorUseCase {

    fun getQuizResult(
        quizList: List<QuizUIState>,
        overallScore: Double,
        quizCategoryName: String
    ): ResultData {

        val correctProgress = overallScore / quizList.size.toFloat()

        val resultData = ResultData(
            kiwi.orbit.compose.icons.R.drawable.ic_orbit_dashboard,
            quizCategoryName,
            correctProgress,
            correctProgress > 0.5,
            quizList
                .filter {
                    it.selectedAnswers.isNotEmpty() && it.receivedScore == 0.0
                }
                .map { wrappedQuizItem ->
                    val incorrectAnswerTag = wrappedQuizItem.selectedAnswers.firstOrNull()
                    val incorrectAnswer = wrappedQuizItem.quiz.answers.firstOrNull {
                        it.tag == incorrectAnswerTag?.selectedTag
                    }

                    IncorrectlyAnsweredQuizModel(
                        wrappedQuizItem.quiz,
                        wrappedQuizItem.quiz.answers.firstOrNull { it.isCorrect }
                            ?.let { listOf(it) } ?: listOf(),
                        incorrectAnswer?.let { listOf(it) } ?: listOf()
                    )
                }
        )
        return resultData
    }

}