package com.example.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log

class MyStartedService : Service() {

    private var isRunning = false

    override fun onCreate() {
        super.onCreate()
        Log.d("MyStartedService", "Service Created")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("MyStartedService", "Service Started")
        isRunning = true

        // Background task
        Thread {
            var counter = 0
            while (isRunning) {
                counter++
                Log.d("MyStartedService", "Counter: $counter")
                Thread.sleep(1000)
            }
        }.start()

        // Agar system kill kare to dobara restart ho
        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        isRunning = false
        Log.d("MyStartedService", "Service Destroyed")
    }

    override fun onBind(intent: Intent?): IBinder? {
        // Started service bind nahi hoti
        return null
    }
}
