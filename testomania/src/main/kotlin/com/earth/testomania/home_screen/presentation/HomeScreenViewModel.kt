package com.earth.testomania.home_screen.presentation

import androidx.annotation.StringRes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.earth.testomania.R
import com.earth.testomania.common.networking.NetworkConnectivityObserver
import com.ramcosta.composedestinations.generated.destinations.*
import com.earth.testomania.home_screen.domain.model.HomeDestinationItem
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeScreenViewModel @Inject constructor(
    val networkObserver: NetworkConnectivityObserver,
) : ViewModel() {

    val generalDestinations = listOf(
        //TODO commenting temporarily, while we fix bug to show correct category on result screen
        //not to delay app release further
        /*HomeDestinationItem(
            name = R.string.technical_tests,
            icon = R.drawable.it,
            destination = HomeInformationalTechnologiesDestination
        ),*/
        // TODO temporarily disabled IT tests (Linux ... SQL); re-enable by uncommenting
        /*
        HomeDestinationItem(
            name = R.string.linux,
            icon = R.drawable.linux,
            destination = HomeLinuxDestination
        ),
        HomeDestinationItem(
            name = R.string.devops,
            icon = R.drawable.devops,
            destination = HomeDevOpsDestination
        ),
        HomeDestinationItem(
            name = R.string.docker,
            icon = R.drawable.docker,
            destination = HomeDockerDestination
        ),
        HomeDestinationItem(
            name = R.string.html,
            icon = R.drawable.html,
            destination = HomeHTMLDestination
        ),
        HomeDestinationItem(
            name = R.string.javascript,
            icon = R.drawable.js,
            destination = HomeJavascriptDestination
        ),
        HomeDestinationItem(
            name = R.string.wordpress,
            icon = R.drawable.wordpress,
            destination = HomeWordpressDestination
        ),
        HomeDestinationItem(
            name = R.string.kubernetes,
            icon = R.drawable.kubernetes,
            destination = HomeKubernetesDestination
        ),
        HomeDestinationItem(
            name = R.string.my_sql,
            icon = R.drawable.mysql,
            destination = HomeMySqlDestination
        ),
        HomeDestinationItem(
            name = R.string.php,
            icon = R.drawable.php,
            destination = HomePHPDestination
        ),
        HomeDestinationItem(
            name = R.string.programing,
            icon = R.drawable.programming,
            destination = HomeProgramingDestination
        ),
        HomeDestinationItem(
            name = R.string.sql,
            icon = R.drawable.database,
            destination = HomeSQLDestination
        ),
        */
        HomeDestinationItem(
            name = R.string.anime_manga,
            icon = R.drawable.anime,
            destination = HomeAnimeMangaDestination
        ),
        HomeDestinationItem(
            name = R.string.computers,
            icon = R.drawable.computers,
            destination = HomeComputersDestination
        ),
        HomeDestinationItem(
            name = R.string.general_knowledge,
            icon = R.drawable.knowelage,
            destination = HomeGeneralKnowledgeDestination
        ),
        HomeDestinationItem(
            name = R.string.music_and_theater,
            icon = R.drawable.theatre,
            destination = HomeMusicalsAndTheatersDestination
        ),
        HomeDestinationItem(
            R.string.books,
            icon = R.drawable.book,
            destination = HomeBookDestination
        ),
        HomeDestinationItem(
            R.string.music,
            icon = R.drawable.music,
            destination = HomeMusicDestination
        ),
        HomeDestinationItem(
            R.string.tv,
            icon = R.drawable.tv,
            destination = HomeTvDestination
        ),
        HomeDestinationItem(
            R.string.animals,
            icon = R.drawable.animal_koala,
            destination = HomeAnimalsDestination
        ),
        HomeDestinationItem(
            R.string.art,
            icon = R.drawable.art,
            destination = HomeArtDestination
        ),
        HomeDestinationItem(
            R.string.board_games,
            icon = R.drawable.board_game,
            destination = HomeBoardGamesDestination
        ),
        HomeDestinationItem(
            R.string.celebrities,
            icon = R.drawable.celebrities,
            destination = HomeCelebritiesDestination
        ),
        HomeDestinationItem(
            R.string.comics,
            icon = R.drawable.comics,
            destination = HomeComicsDestination
        ),
        HomeDestinationItem(
            R.string.gadgets,
            icon = R.drawable.gadget,
            destination = HomeGadgetsDestination
        ),
        HomeDestinationItem(
            R.string.geography,
            icon = R.drawable.geography,
            destination = HomeGeographyDestination
        ),
        HomeDestinationItem(
            R.string.history,
            icon = R.drawable.history,
            destination = HomeHistoryDestination
        ),
        HomeDestinationItem(
            R.string.math,
            icon = R.drawable.math,
            destination = HomeMathDestination
        ),
        HomeDestinationItem(
            R.string.movies,
            icon = R.drawable.movies,
            destination = HomeMoviesDestination
        ),
        HomeDestinationItem(
            R.string.mythology,
            icon = R.drawable.mythology,
            destination = HomeMythDestination
        ),
        HomeDestinationItem(
            R.string.nature,
            icon = R.drawable.nature,
            destination = HomeNatureDestination
        ),
        HomeDestinationItem(
            R.string.politics,
            icon = R.drawable.politics,
            destination = HomePoliticsDestination
        ),
        HomeDestinationItem(
            R.string.sports,
            icon = R.drawable.sports,
            destination = HomeSportsDestination
        ),
        HomeDestinationItem(
            R.string.vehicles,
            icon = R.drawable.vehilces,
            destination = HomeVehiclesDestination
        ),
        HomeDestinationItem(
            R.string.video_games,
            icon = R.drawable.video_games,
            destination = HomeVideoGamesDestination
        ),
    )

    val drivingLicenceDestinations = listOf(
        HomeDestinationItem(
            name = R.string.driving_license_category_a,
            icon = R.drawable.ic_driver_license,
            destination = HomeDrivingLicenceDestination
        ),
        HomeDestinationItem(
            name = R.string.driving_license_coming_soon,
            icon = R.drawable.ic_driver_license,
        ),
    )

    var category by mutableStateOf(HomeCategory.All)
        private set

    val sections: List<HomeSection>
        get() {
            val driving = HomeSection(R.string.driving_license_tests, drivingLicenceDestinations)
            val general = HomeSection(R.string.general_tests, generalDestinations)
            return when (category) {
                HomeCategory.All -> listOf(driving, general)
                HomeCategory.DrivingLicence -> listOf(driving)
                HomeCategory.General -> listOf(general)
            }
        }

    fun selectCategory(value: HomeCategory) {
        category = value
    }
}

enum class HomeCategory { All, DrivingLicence, General }

data class HomeSection(@StringRes val title: Int, val items: List<HomeDestinationItem>)
