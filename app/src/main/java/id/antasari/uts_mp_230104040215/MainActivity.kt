package id.antasari.uts_mp_230104040215

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import id.antasari.uts_mp_230104040215.data.UserPreferences
import id.antasari.uts_mp_230104040215.navigation.AppRoutes
import id.antasari.uts_mp_230104040215.ui.DashboardScreen
import id.antasari.uts_mp_230104040215.ui.LoginScreen
import id.antasari.uts_mp_230104040215.ui.SplashScreen
import id.antasari.uts_mp_230104040215.ui.theme.UTSMPTheme

/**
 * MainActivity - File utama aplikasi
 * Mengelola navigasi dan inisialisasi UserPreferences
 *
 * UTS Pemrograman Mobile - Paket C
 * Dibuat oleh: Helma Afifah
 * NIM: 230104040215
 *
 * Fitur:
 * - Splash Screen dengan pengecekan data login
 * - Login Screen dengan validasi hardcoded
 * - Dashboard Screen dengan logout
 * - Penyimpanan data menggunakan SharedPreferences
 */
class MainActivity : ComponentActivity() {

    // Inisialisasi UserPreferences
    private lateinit var userPrefs: UserPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Buat instance UserPreferences
        userPrefs = UserPreferences(applicationContext)

        setContent {
            // Terapkan tema Modern Blue (Material3)
            UTSMPTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Setup Navigation Controller
                    val navController = rememberNavController()

                    // Setup Navigation Host
                    NavHost(
                        navController = navController,
                        startDestination = AppRoutes.SPLASH // Mulai dari Splash
                    ) {
                        // Route 1: Splash Screen
                        composable(route = AppRoutes.SPLASH) {
                            SplashScreen(
                                navController = navController,
                                userPrefs = userPrefs
                            )
                        }

                        // Route 2: Login Screen
                        composable(route = AppRoutes.LOGIN) {
                            LoginScreen(
                                navController = navController,
                                userPrefs = userPrefs
                            )
                        }

                        // Route 3: Dashboard Screen (dengan parameter username)
                        composable(
                            route = AppRoutes.DASHBOARD,
                            arguments = listOf(
                                navArgument("username") {
                                    type = NavType.StringType
                                }
                            )
                        ) { backStackEntry ->
                            // Ambil username dari argumen navigasi
                            val username =
                                backStackEntry.arguments?.getString("username") ?: "Tamu"

                            DashboardScreen(
                                navController = navController,
                                userPrefs = userPrefs,
                                username = username
                            )
                        }
                    }
                }
            }
        }
    }
}
