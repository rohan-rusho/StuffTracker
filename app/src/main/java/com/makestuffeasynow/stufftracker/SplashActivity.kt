package com.makestuffeasynow.stufftracker

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.OvershootInterpolator
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val ivLogo = findViewById<ImageView>(R.id.iv_logo)
        val tvAppName = findViewById<TextView>(R.id.tv_app_name)

        // Logo Pop-up Animation
        ivLogo.animate()
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(1000)
            .setInterpolator(OvershootInterpolator())
            .start()

        // Typing Animation for App Name
        val appName = "StuffTracker"
        var currentIndex = 0
        val handler = Handler(Looper.getMainLooper())
        
        val typingRunnable = object : Runnable {
            override fun run() {
                if (currentIndex <= appName.length) {
                    tvAppName.text = appName.substring(0, currentIndex)
                    currentIndex++
                    handler.postDelayed(this, 100)
                }
            }
        }
        handler.postDelayed(typingRunnable, 500)

        // Navigate to MainActivity after animations
        handler.postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            finish()
        }, 3000)
    }
}
