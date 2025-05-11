import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cz.cvut.fel.zan.R
import cz.cvut.fel.zan.entity.User


@Composable
fun ProfileView() {
    // Představme si nějakého ukázkového uživatele
    val user = User(
        username = "zan123",
        name = "Jan",
        lastName = "Novák",
        weight = 75f,  // kg
        height = 1.8f  // m
    )

    Surface(
        modifier = Modifier.fillMaxSize().systemBarsPadding(),
        color = MaterialTheme.colorScheme.background
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center // Zarovná obsah na střed
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "User Profile",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 24.dp)
                )
                Image(
                    painter = painterResource(id = R.drawable.profile_picture), // Obrázek ze složky drawable
                    contentDescription = "Profile Picture",
                    modifier = Modifier
                        .size(120.dp) // Velikost obrázku
                        .padding(bottom = 24.dp)
                        .clip(CircleShape) // Kulatý tvar
                )

                Text("Username: ${user.username}", fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))

                Text("Name: ${user.name} ${user.lastName}", fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))

                Text("Weight: ${user.weight} kg", fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))

                Text("Height: ${user.height} m", fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    "BMI: ${String.format("%.2f", user.bmi)}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}