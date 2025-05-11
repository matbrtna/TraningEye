package cz.cvut.fel.zan

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.*
import cz.cvut.fel.zan.models.TrainingViewModel
import cz.cvut.fel.zan.ui.theme.TrainingEyeTheme
import androidx.room.Room
import cz.cvut.fel.zan.database.TrainingDatabase
import cz.cvut.fel.zan.navigation.BottomNavigationBar
import cz.cvut.fel.zan.navigation.NavigationHost
import androidx.compose.runtime.Composable
import cz.cvut.fel.zan.models.SearchViewModel
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.systemBars
import androidx.core.view.WindowCompat
import cz.cvut.fel.zan.repository.UserRepository


data class BottomNavigationItem(
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
)

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {

    private val db by lazy {
        Room.databaseBuilder(
            applicationContext,
            TrainingDatabase::class.java,
            name = "trainings.db"
        ).fallbackToDestructiveMigration().build()

    }


    val trainingViewModel by viewModels<TrainingViewModel>(
        factoryProducer = {
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return TrainingViewModel(db.dao) as T
                }
            }
        }
    )






    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            TrainingEyeTheme {
//                val state by viewModel.state.
                val navController = rememberNavController()
                val selectedItemIndex = rememberSaveable { mutableStateOf(1) }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        contentWindowInsets = WindowInsets.systemBars,
                        bottomBar = {
                            BottomNavigationBar(
                                selectedItemIndex = selectedItemIndex.value,
                                onItemSelected = { index ->
                                    selectedItemIndex.value = index
                                    when (index) {
                                        0 -> navController.navigate("search")
                                        1 -> navController.navigate("home")
                                        2 -> navController.navigate("settings")
                                        3 -> navController.navigate("add")
                                    }
                                }
                            )
                        }
                    ) {
                        NavigationHost(navController = navController, viewModel =trainingViewModel)
                    }
                }
            }
        }
    }
}








//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    TrainingEyeTheme {
//        Text(text = "Hello Android")
//    }
//}


