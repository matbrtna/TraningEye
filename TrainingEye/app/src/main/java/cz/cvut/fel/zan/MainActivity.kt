package cz.cvut.fel.zan

import android.annotation.SuppressLint
import android.app.AlarmManager
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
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
import androidx.compose.ui.text.font.FontVariation.Settings
import androidx.core.view.WindowCompat
import cz.cvut.fel.zan.repository.TrainingRepository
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
    val repository = TrainingRepository()


    val trainingViewModel by viewModels<TrainingViewModel>(
        factoryProducer = {
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return TrainingViewModel(db.dao,repository) as T
                }
            }
        }
    )






    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        requestNotificationPermission()
        requestExactAlarmPermission()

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
    private fun requestNotificationPermission() {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            if (checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissions(
                    arrayOf(android.Manifest.permission.POST_NOTIFICATIONS),
                    1001
                )
            }
        }
    }
    private fun requestExactAlarmPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val alarmManager = getSystemService(AlarmManager::class.java)
            if (!alarmManager.canScheduleExactAlarms()) {
                val intent = Intent(android.provider.Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM).apply {
                    data = android.net.Uri.parse("package:$packageName")
                }
                startActivity(intent)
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


