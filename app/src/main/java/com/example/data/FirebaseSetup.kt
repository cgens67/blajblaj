package com.example.data

import android.content.Context
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions

object FirebaseSetup {
    fun initialize(context: Context) {
        if (FirebaseApp.getApps(context).isEmpty()) {
            val options = FirebaseOptions.Builder()
                .setApiKey("AIzaSyBz0OfcaW50Ug7omcs-U_WSIo0BjdVKZdI")
                .setApplicationId("1:867205730183:web:534666800bc7b2513fcd22")
                .setProjectId("studentlist2026")
                .build()
            FirebaseApp.initializeApp(context, options)
        }
    }
}
