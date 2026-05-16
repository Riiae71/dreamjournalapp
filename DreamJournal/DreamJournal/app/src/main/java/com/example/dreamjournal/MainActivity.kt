package com.example.dreamjournal

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_main)

        // Apply background colour based on saved preference
        val prefs = PreferencesHelper(this)
        val bgColor = if (prefs.isDarkMode()) 0xFF0a0a2e.toInt() else 0xFFf0eeff.toInt()
        findViewById<FrameLayout>(R.id.fragment_container).setBackgroundColor(bgColor)

        // Load HomeFragment when app first opens
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, HomeFragment())
            .commit()

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_nav)

        bottomNav.setOnItemSelectedListener { item ->
            val fragment = when (item.itemId) {
                R.id.nav_home     -> HomeFragment()
                R.id.nav_journal  -> JournalFragment()
                R.id.nav_settings -> SettingsFragment()
                else              -> HomeFragment()
            }
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit()
            true
        }

        // Show info modal on very first open
        if (prefs.isFirstOpen()) {
            showWelcomeModal()
            prefs.setFirstOpenDone()
        }
    }

    private fun showWelcomeModal() {
        val dialogView = LayoutInflater.from(this)
            .inflate(R.layout.dialog_info, null)

        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .setPositiveButton("Start Dreaming") { d, _ -> d.dismiss() }
            .create()

        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.show()
        dialog.getButton(AlertDialog.BUTTON_POSITIVE)
            ?.setTextColor(resources.getColor(android.R.color.white, null))
    }
}