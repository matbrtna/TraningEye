package cz.cvut.fel.zan.navigation

import ProfileView
import SearchScreen
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import cz.cvut.fel.zan.BottomNavigationItem
import cz.cvut.fel.zan.models.TrainingViewModel
import cz.cvut.fel.zan.screens.AddTrainingScreen
import cz.cvut.fel.zan.screens.HomeScreenView
//import cz.cvut.fel.zan.screens.ProfileView
import cz.cvut.fel.zan.screens.TrainingDetailScreen
//import kotlin.Int
//import com.google.accompanist.navigation.animation.AnimatedNavHost
//import com.google.accompanist.navigation.animation.composable
import androidx.compose.animation.*

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun NavigationHost(navController: NavHostController, viewModel: TrainingViewModel ) {
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("search") {
            SearchScreen{ trainingId ->
                navController.navigate("training_detail/$trainingId")
            }
        }
        composable("home") {
            HomeScreenView(
                navigateToTrainingDetail = { training ->
                    navController.navigate("training_detail/${training.id}")
                },
                trainingViewModel = viewModel)
        }
        composable(
            "training_detail/{trainingId}",
            arguments = listOf(navArgument("trainingId") { type = NavType.IntType })
        ){ backStackEntry ->
            val trainingId = backStackEntry.arguments?.getInt("trainingId") ?: return@composable
            // Pokud je trainingId null, můžete se vrátit nebo něco jiného udělat
            TrainingDetailScreen(trainingId)
        }
        composable("settings") {
            ProfileView()
        }
        composable("add") {
            AddTrainingScreen(trainingViewModel = viewModel)
        }
    }
}

@Composable
fun BottomNavigationBar(
    selectedItemIndex: Int,
    onItemSelected: (Int) -> Unit
) {
    val items = listOf(
        BottomNavigationItem(
            title = "Search",
            selectedIcon = Icons.Filled.Search,
            unselectedIcon = Icons.Outlined.Search,
        ),
        BottomNavigationItem(
            title = "Home",
            selectedIcon = Icons.Filled.Home,
            unselectedIcon = Icons.Outlined.Home,
        ),
        BottomNavigationItem(
            title = "Settings",
            selectedIcon = Icons.Filled.Settings,
            unselectedIcon = Icons.Outlined.Settings,
        ),
        BottomNavigationItem(
            title = "Add",
            selectedIcon = Icons.Filled.Add,
            unselectedIcon = Icons.Outlined.Add,
        ),
    )

    NavigationBar {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedItemIndex == index,
                onClick = { onItemSelected(index) },
                label = { Text(text = item.title) },
                alwaysShowLabel = false,
                icon = {
                    Icon(
                        imageVector = if (index == selectedItemIndex) item.selectedIcon else item.unselectedIcon,
                        contentDescription = item.title
                    )
                }
            )
        }
    }
}