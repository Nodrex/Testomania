package com.earth.testomania.driving_licence.data

data class DrivingLicenceQuestionDto(
    val id: Int,
    val imageId: Int?,
    val question: String,
    val answers: List<AnswerDto>,
    val rightAnswer: Int,
    val explanation: String? = null,
) {
    data class AnswerDto(
        val answer: String,
        val answerNumbering: Int,
    )
}
