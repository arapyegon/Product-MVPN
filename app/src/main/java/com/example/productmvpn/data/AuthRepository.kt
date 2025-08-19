package com.example.productmvpn.data

import android.content.Context
import android.util.Log
import com.google.gson.Gson
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.gotrue.GoTrue
import io.github.jan.supabase.gotrue.providers.builtin.Email
import io.github.jan.supabase.gotrue.user.UserInfo
import io.github.jan.supabase.gotrue.user.UserSession

class AuthRepository(private val context: Context) {

    private val sharedPrefs = context.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)

    // Replace with your actual Supabase credentials
    private val SUPABASE_URL = "https://YOUR_PROJECT.supabase.co"
    private val SUPABASE_ANON_KEY = "YOUR_SUPABASE_ANON_KEY"

    private val supabase: SupabaseClient = createSupabaseClient(
        supabaseUrl = SUPABASE_URL,
        supabaseKey = SUPABASE_ANON_KEY
    ) {
        install(GoTrue)
    }

    suspend fun registerUser(email: String, password: String): Boolean {
        return try {
            supabase.gotrue.signUpWith(Email) {
                this.email = email
                this.password = password
            }
            true
        } catch (e: Exception) {
            Log.e("AuthRepository", "Register error: ${e.message}")
            false
        }
    }

    suspend fun loginUser(email: String, password: String): Boolean {
        return try {
            val session = supabase.gotrue.loginWith(Email) {
                this.email = email
                this.password = password
            }
            saveSession(session)
            true
        } catch (e: Exception) {
            Log.e("AuthRepository", "Login error: ${e.message}")
            false
        }
    }

    fun isUserLoggedIn(): Boolean {
        return sharedPrefs.getString("session", null) != null
    }

    fun getCurrentUser(): UserInfo? {
        val json = sharedPrefs.getString("session", null) ?: return null
        val session = Gson().fromJson(json, UserSession::class.java)
        return session.user
    }

    private fun saveSession(session: UserSession) {
        sharedPrefs.edit()
            .putString("session", Gson().toJson(session))
            .apply()
    }

    fun logout() {
        sharedPrefs.edit().remove("session").apply()
    }
}
