package id.antasari.uts_mp_230104040215.data

import android.content.Context
import android.content.SharedPreferences

/**
 * Helper class untuk mengelola penyimpanan data login
 * menggunakan SharedPreferences
 *
 * Dibuat oleh: Helma Afifah (230104040215)
 * Untuk: UTS Pemrograman Mobile - Paket C
 */
class UserPreferences(context: Context) {

    // Nama file SharedPreferences
    private val PREFS_NAME = "uts_mp_prefs"

    // Key untuk menyimpan username
    private val KEY_USERNAME = "key_username"

    // Inisialisasi SharedPreferences
    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    /**
     * Menyimpan username ke SharedPreferences
     * Dipanggil saat user login dengan checkbox "Ingat saya" tercentang
     */
    fun saveUsername(username: String) {
        val editor = prefs.edit()
        editor.putString(KEY_USERNAME, username)
        editor.apply() // Simpan secara asynchronous
    }

    /**
     * Mengambil username yang tersimpan
     * Return null jika tidak ada data tersimpan
     */
    fun getUsername(): String? {
        return prefs.getString(KEY_USERNAME, null)
    }

    /**
     * Menghapus username dari SharedPreferences
     * Dipanggil saat user logout
     */
    fun clearUsername() {
        val editor = prefs.edit()
        editor.remove(KEY_USERNAME)
        editor.apply() // Hapus secara asynchronous
    }
}