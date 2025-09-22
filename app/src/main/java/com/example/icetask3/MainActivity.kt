package com.example.icetask3

import android.os.Bundle
import androidx.activity.ComponentActivity
import com.google.firebase.messaging.FirebaseMessaging

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Subscribe to topics for notifications
        FirebaseMessaging.getInstance().subscribeToTopic("nearby")
        FirebaseMessaging.getInstance().subscribeToTopic("trending")
    }
}
