package com.example.dreamjournal

import android.content.Intent
import android.os.Bundle
import android.view.animation.AlphaAnimation
import android.view.animation.AnimationSet
import android.view.animation.ScaleAnimation
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Hide the action bar on splash screen
        supportActionBar?.hide()

        // Animate the moon and text fading in
        animateSplash()

        // After 2.5 seconds, go to MainActivity
        android.os.Handler(mainLooper).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish() // remove splash from back stack so back button doesn't return to it
        }, 2500)
    }

    private fun animateSplash() {
        val moon    = findViewById<TextView>(R.id.txtMoon)
        val appName = findViewById<TextView>(R.id.txtAppName)
        val tagline = findViewById<TextView>(R.id.txtTagline)
        val loading = findViewById<TextView>(R.id.txtLoading)

        // Fade + scale animation for the moon
        val moonAnim = AnimationSet(true).apply {
            addAnimation(AlphaAnimation(0f, 1f).apply { duration = 1000 })
            addAnimation(ScaleAnimation(
                0.5f, 1f, 0.5f, 1f,
                ScaleAnimation.RELATIVE_TO_SELF, 0.5f,
                ScaleAnimation.RELATIVE_TO_SELF, 0.5f
            ).apply { duration = 1000 })
            fillAfter = true // stay visible after animation ends
        }

        // Simple fade in for text elements
        val fadeIn = AlphaAnimation(0f, 1f).apply {
            duration  = 800
            startOffset = 600  // start after moon appears
            fillAfter = true
        }

        val fadeInDelayed = AlphaAnimation(0f, 1f).apply {
            duration    = 800
            startOffset = 900
            fillAfter   = true
        }

        val fadeInLoading = AlphaAnimation(0f, 0.6f).apply {
            duration    = 600
            startOffset = 1400
            fillAfter   = true
        }

        // Apply animations
        moon.startAnimation(moonAnim)
        appName.startAnimation(fadeIn)
        tagline.startAnimation(fadeInDelayed)
        loading.startAnimation(fadeInLoading)
    }
}