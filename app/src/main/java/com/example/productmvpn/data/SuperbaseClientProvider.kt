package com.example.productmvpn.data

import android.net.http.HttpResponseCache.install
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
//import io.github.jan.supabase.gotrue.GoTrue

import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.storage.Storage

object SupabaseClientProvider {
    val supabase: SupabaseClient = createSupabaseClient(
        supabaseUrl = "https://fmgkqxbvfxxzjogyfdfe.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImZtZ2txeGJ2Znh4empvZ3lmZGZlIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTUyNDQ3MjQsImV4cCI6MjA3MDgyMDcyNH0.8rBH7xAMHoL_wWX803cvyHMFRmvAFGkuTkGcLUipQ5s"
    ) {
//        install(GoTrue)
        install(Postgrest)
        install(Storage)
    }
}