package com.earth.testomania.quiz_screen.ui_components

import android.content.Intent
import android.net.Uri
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstrainedLayoutReference
import androidx.constraintlayout.compose.ConstraintLayoutScope
import com.earth.testomania.R
import com.earth.testomania.common.custom_ui_components.SheetController
import com.earth.testomania.common.model.QuizUIState
import com.ramcosta.composedestinations.generated.destinations.HomeResultDestination
import com.earth.testomania.quiz_categories.viewmodel.DestinationViewModel
import com.earth.testomania.result_screen.domain.use_case.ResultDataCollectorUseCase
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import kiwi.orbit.compose.ui.controls.Icon
import kiwi.orbit.compose.ui.controls.SurfaceCard
import kotlinx.coroutines.launch

@Composable
fun ConstraintLayoutScope.BottomBar(
    navigation: ConstrainedLayoutReference,
    pager: ConstrainedLayoutReference,
    pagerState: PagerState,
    quizList: List<QuizUIState>,
    navigator: DestinationsNavigator,
    viewModel: DestinationViewModel,
    feedbackSheet: SheetController,
    explanationSheet: SheetController,
) {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    BottomAppBar(
        modifier =
        Modifier
            .fillMaxWidth()
            .constrainAs(navigation) {
                top.linkTo(pager.bottom)
                bottom.linkTo(parent.bottom)
            },
        actions = {
            Spacer(modifier = Modifier.width(10.dp))
            BottomBarItem(R.string.navigation_finish, R.drawable.finish_line) {
                navigator.navigateUp()
                navigator.navigate(
                    HomeResultDestination(
                        ResultDataCollectorUseCase().getQuizResult(
                            quizList,
                            viewModel.overallScore,
                            quizList.firstOrNull()?.quiz?.category ?: "Quiz"
                        )
                    )
                )
            }
            if (quizList.getOrNull(pagerState.currentPage)?.quiz?.explanation?.isNotBlank() == true) {
                BottomBarItem(R.string.explanation, R.drawable.ic_outline_info) {
                    explanationSheet.show()
                }
            }
            BottomBarItem(R.string.feedback, R.drawable.ic_feedback) {
                feedbackSheet.show()
            }
            BottomBarItem(R.string.help, R.drawable.google_logo_outline) {
                context.startActivity(Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://www.google.com/search?q=${viewModel.getCurrentQuiz().quiz.question}")
                    ))
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    scope.launch {
                        if (pagerState.pageCount == pagerState.currentPage + 1) {
                            val unansweredQuestion =
                                findFirstIndexOfUnansweredQuestion(quizList, pagerState)

                            pagerState.animateScrollToPage(unansweredQuestion)

                        } else {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    }
                },
                containerColor = BottomAppBarDefaults.bottomAppBarFabColor,
                elevation = FloatingActionButtonDefaults.bottomAppBarFabElevation()
            ) {
                Icon(
                    //modifier = Modifier.fillMaxSize().padding(10.dp),
                    painter = painterResource(id = kiwi.orbit.compose.icons.R.drawable.ic_orbit_chevron_double_forward),
                    contentDescription = "",
                    tint = if (isSystemInDarkTheme()) Color.White else Color.Black,
                )
            }
        }
    )
}

@Composable
private fun BottomBarItem(
    @StringRes strId: Int,
    @DrawableRes drawableId: Int,
    onClick: () -> Unit
) {
    //TODO need to detect nav bar height
    SurfaceCard(
        modifier = Modifier
            .size(height = 60.dp, width = 65.dp),
        shape = RoundedCornerShape(10.dp),
        backgroundColor = Color.Transparent,
        elevation = 0.dp,
        enabled = true,
        onClick = {
            onClick()
        }) {
        val name = stringResource(strId)
        Icon(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            painter = painterResource(drawableId),
            contentDescription = name,
            tint = if (isSystemInDarkTheme()) Color.White else Color.Black,
        )
    }
}

private fun findFirstIndexOfUnansweredQuestion(
    quizList: List<QuizUIState>,
    pagerState: PagerState,
): Int {
    return quizList.indexOfFirst {
        it.selectedAnswers.isEmpty()
    }.takeIf { it >= 0 } ?: pagerState.currentPage
}
