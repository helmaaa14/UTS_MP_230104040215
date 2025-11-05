package id.antasari.uts_mp_230104040215.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.uts_mp_230104040215.data.UserPreferences
import id.antasari.uts_mp_230104040215.navigation.AppRoutes
import kotlinx.coroutines.delay

/**
 * Screen 1: Splash Screen
 * Fungsi:
 * - Mengecek apakah ada data login tersimpan
 * - Jika ada, auto-login ke Dashboard
 * - Jika tidak, tampilkan tombol "Masuk"
 *
 * Dibuat oleh: Helma Afifah (230104040215)
 */
@Composable
fun SplashScreen(
    navController: NavController,
    userPrefs: UserPreferences
) {
    // Jalankan hanya sekali saat muncul
    LaunchedEffect(Unit) {
        delay(1500) // Delay agar splash sempat terlihat

        val savedUsername = userPrefs.getUsername()

        if (savedUsername != null) {
            // Auto-login langsung ke dashboard
            navController.navigate(AppRoutes.dashboardRoute(savedUsername)) {
                popUpTo(AppRoutes.SPLASH) { inclusive = true }
            }
        }
    }

    // Tampilan splash dengan gradasi biru
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary,      // Navy Blue
                        MaterialTheme.colorScheme.primaryContainer // Baby Blue
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Judul aplikasi
            Text(
                text = "UTS Mobile Programming",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Helma Afifah",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White.copy(alpha = 0.9f)
            )

            Text(
                text = "230104040215",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.8f)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Tombol "Masuk"
            Button(
                onClick = {
                    navController.navigate(AppRoutes.LOGIN) {
                        popUpTo(AppRoutes.SPLASH) { inclusive = true }
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = Color.Black
                ),
                modifier = Modifier.padding(horizontal = 32.dp)
            ) {
                Text(
                    text = "Masuk",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp)
                )
            }
        }
    }
}
