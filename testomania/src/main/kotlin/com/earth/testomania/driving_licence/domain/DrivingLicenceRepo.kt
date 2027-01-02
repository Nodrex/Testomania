package com.earth.testomania.driving_licence.domain

import com.earth.testomania.common.model.Quiz

interface DrivingLicenceRepo {

    /** Returns [count] random questions, or all of them when [count] is larger. */
    suspend fun getRandomQuizzes(count: Int): List<Quiz>
}
