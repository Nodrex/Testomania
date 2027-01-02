package com.earth.testomania.driving_licence.presentation

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.earth.testomania.common.data.DataState
import com.earth.testomania.common.data.SuccessMetaData
import com.earth.testomania.common.model.Quiz
import com.earth.testomania.driving_licence.domain.DrivingLicenceRepo
import com.earth.testomania.quiz_categories.usecase.GetQuizUseCase
import com.earth.testomania.quiz_categories.viewmodel.DestinationViewModel
import com.earth.testomania.quiz_screen.MainQuizScreen
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootGraph
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

const val ROUTE_DRIVING_LICENCE = "home/driving_licence"

private const val QUESTIONS_PER_TEST = 30

@Destination<RootGraph>(route = ROUTE_DRIVING_LICENCE)
@Composable
fun DrivingLicenceScreen(navigator: DestinationsNavigator) {
    val viewModel: DrivingLicenceViewModel = hiltViewModel()
    MainQuizScreen(navigator, viewModel)
}

class GetDrivingLicenceUseCase @Inject constructor(
    private val repository: DrivingLicenceRepo
) : GetQuizUseCase() {

    override suspend fun getRepResult(): Flow<DataState<List<Quiz>>> = flow {
        emit(
            DataState.Success(
                SuccessMetaData(),
                repository.getRandomQuizzes(QUESTIONS_PER_TEST)
            )
        )
    }

    override fun getAPIUrl() = "res/raw/driving_licence_tests.json"
}

@HiltViewModel
class DrivingLicenceViewModel @Inject constructor(
    useCase: GetDrivingLicenceUseCase,
    dispatcher: CoroutineDispatcher
) : DestinationViewModel(useCase, dispatcher)
