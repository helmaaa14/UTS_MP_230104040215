package id.antasari.uts_mp_230104040215.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.uts_mp_230104040215.data.UserPreferences
import id.antasari.uts_mp_230104040215.navigation.AppRoutes

/**
 * Screen 3: Dashboard Screen
 * Fungsi:
 * - Menampilkan sapaan dengan username
 * - Tombol logout untuk menghapus data dan kembali ke login
 *
 * Dibuat oleh: Helma Afifah (230104040215)
 */
@Composable
fun DashboardScreen(
    navController: NavController,
    userPrefs: UserPreferences,
    username: String // Diterima dari parameter navigasi
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Sapaan kepada user
        Text(
            text = "Selamat Datang! 👋",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Tampilkan username yang login
        Text(
            text = username,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Anda berhasil login ke aplikasi",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Informasi tambahan
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "UTS Pemrograman Mobile",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Paket C - Remember Me Feature",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Helma Afifah (230104040215)",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.DarkGray
                )
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        // Tombol Logout
        Button(
            onClick = {
                // Hapus data login dari SharedPreferences
                userPrefs.clearUsername()

                // Navigasi kembali ke Login Screen
                navController.navigate(AppRoutes.LOGIN) {
                    // Hapus riwayat navigasi agar tidak bisa kembali ke dashboard
                    popUpTo(navController.graph.startDestinationId) {
                        inclusive = true
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .padding(horizontal = 16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = Color.Black
            )
        ) {
            Text(
                text = "Logout & Hapus Data",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Data login akan dihapus setelah logout",
            style = MaterialTheme.typography.labelSmall,
            color = Color.Gray
        )
    }
}
