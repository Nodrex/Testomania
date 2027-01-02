package com.earth.testomania.home_screen.presentation.ui_components

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.earth.testomania.R
import com.earth.testomania.common.custom_ui_components.AppTopBar
import com.earth.testomania.common.data.Developer
import com.earth.testomania.common.data.developers
import com.earth.testomania.common.log
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootGraph
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import kiwi.orbit.compose.ui.controls.ChoiceTile
import kiwi.orbit.compose.ui.controls.Icon
import kiwi.orbit.compose.ui.controls.Text

const val ABOUT_ROUT = "about"

@Destination<RootGraph>(route = ABOUT_ROUT)
@Composable
fun AboutScreen(navigator: DestinationsNavigator) {
    Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
        AppTopBar(
            title = stringResource(R.string.about),
            icon = kiwi.orbit.compose.icons.R.drawable.ic_orbit_chevron_backward,
            iconDescription = stringResource(R.string.back),
            onIconClick = { navigator.popBackStack() },
        )
        AboutContent()
    }
}

@Composable
private fun AboutContent() {
    val context = LocalContext.current
    val appGithubUrl = stringResource(id = R.string.app_github_url)

    Column(
        Modifier.verticalScroll(rememberScrollState())
    ) {
        Text(
            modifier = Modifier.padding(all = 20.dp),
            fontSize = 16.sp,
            text = stringResource(id = R.string.about_app)
        )

        Row(modifier = Modifier
            .wrapContentSize()
            .padding(start = 20.dp, end = 20.dp, bottom = 20.dp)
            .clickable {
                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(appGithubUrl)))
            }
        ) {
            Icon(
                painter = painterResource(id = kiwi.orbit.compose.icons.R.drawable.ic_orbit_github),
                contentDescription = "",
            )
            Text(
                modifier = Modifier.padding(start = 10.dp),
                fontSize = 16.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                text = appGithubUrl
            )
        }

        Text(
            modifier = Modifier.padding(start = 12.dp, bottom = 8.dp, end = 10.dp),
            fontSize = 14.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            text = stringResource(id = R.string.creator_developers)
        )

        developers.forEach {
            AboutDeveloper(it)
        }
    }
}

@Composable
fun AboutDeveloper(developer: Developer) {
    val context = LocalContext.current

    ChoiceTile(
        modifier = Modifier
            .padding(
                start = 10.dp,
                end = 10.dp,
                bottom = 10.dp
            )
            //do not like to hardcode height, but no choice because of Kiwi's ChoiceTile
            .height(50.dp), //TODO  needs to be checked in case fo different font sizes
        selected = false,
        showRadio = false,
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = developer.fullName)

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    val githubTitle = stringResource(id = R.string.github)
                    val installBrowserForGithub =
                        stringResource(id = R.string.install_browser, githubTitle)
                    Icon(
                        modifier = Modifier.clickable {
                            openBrowser(
                                context,
                                developer.githubProfileLink,
                                installBrowserForGithub
                            )
                        },
                        painter = painterResource(id = kiwi.orbit.compose.icons.R.drawable.ic_orbit_github),
                        contentDescription = "",
                    )

                    val linkedInTitle = stringResource(id = R.string.linkedin)
                    val installBrowserForLinkedIn =
                        stringResource(id = R.string.install_browser, linkedInTitle)
                    Icon(
                        modifier = Modifier.clickable {
                            openBrowser(
                                context,
                                developer.linkedinProfileLink,
                                installBrowserForLinkedIn
                            )
                        },
                        painter = painterResource(id = kiwi.orbit.compose.icons.R.drawable.ic_orbit_linkedin),
                        contentDescription = "",
                    )
                }
            }
        },
        onSelect = {}
    )
}

private fun openBrowser(context: Context, url: String, toastText: String) {
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    } catch (e: Exception) {
        log(e)
        Toast.makeText(context, toastText, Toast.LENGTH_LONG).show()
    }
}