package id.antasari.uts_mp_230104040215.navigation

/**
 * Object untuk menyimpan semua konstanta rute navigasi
 * Memudahkan pengelolaan navigasi dan menghindari typo
 *
 * Dibuat oleh: Helma Afifah (230104040215)
 */
object AppRoutes {

    // Rute untuk Splash Screen (layar pertama)
    const val SPLASH = "splash"

    // Rute untuk Login Screen (layar kedua)
    const val LOGIN = "login"

    // Rute untuk Dashboard Screen dengan parameter username
    // Format: dashboard/{username}
    const val DASHBOARD = "dashboard/{username}"

    /**
     * Helper function untuk membuat rute dashboard dengan username
     * Contoh: dashboardRoute("mhs") akan menghasilkan "dashboard/mhs"
     */
    fun dashboardRoute(username: String): String {
        return "dashboard/$username"
    }
}