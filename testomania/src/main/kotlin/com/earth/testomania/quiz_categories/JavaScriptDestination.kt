package com.earth.testomania.quiz_categories

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.earth.testomania.apis.quiz.quizapi.domain.model.QuizApiCategory
import com.earth.testomania.apis.quiz.quizapi.domain.repository.QuizRepository
import com.earth.testomania.quiz_categories.usecase.QuizApiBaseUrlUseCase
import com.earth.testomania.quiz_categories.viewmodel.DestinationViewModel
import com.earth.testomania.quiz_screen.MainQuizScreen
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootGraph
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import javax.inject.Inject

const val ROUTE_JAVASCRIPT = "home/javascript"

@Destination<RootGraph>(route = ROUTE_JAVASCRIPT)
@Composable
fun JavaScriptQuiz(navigator: DestinationsNavigator) {
    val viewModel: JavaScriptViewModel = hiltViewModel()
    MainQuizScreen(navigator, viewModel)
}

class GetJavaScriptUseCse @Inject constructor(private val repository: QuizRepository) :
    QuizApiBaseUrlUseCase() {

    override suspend fun getRepResult() = repository.getQuizList(QuizApiCategory.JavaScript)

}

@HiltViewModel
class JavaScriptViewModel @Inject constructor(
    useCase: GetJavaScriptUseCse,
    dispatcher: CoroutineDispatcher
) : DestinationViewModel(
    useCase,
    dispatcher
)