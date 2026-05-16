package com.example.dreamjournal

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.widget.SwitchCompat
import androidx.fragment.app.Fragment

class SettingsFragment : Fragment() {

    private lateinit var prefs: PreferencesHelper

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_settings, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        prefs = PreferencesHelper(requireContext())

        // Apply theme
        val bgColor = if (prefs.isDarkMode()) 0xFF0a0a2e.toInt() else 0xFFf0eeff.toInt()
        view.setBackgroundColor(bgColor)

        val editUsername   = view.findViewById<EditText>(R.id.editUsername)
        val btnSaveName    = view.findViewById<Button>(R.id.btnSaveName)
        val switchDarkMode = view.findViewById<SwitchCompat>(R.id.switchDarkMode)
        val radioGroup     = view.findViewById<RadioGroup>(R.id.radioNotifTime)
        val radioMorning   = view.findViewById<RadioButton>(R.id.radioMorning)
        val radioNight     = view.findViewById<RadioButton>(R.id.radioNight)
        val radioBoth      = view.findViewById<RadioButton>(R.id.radioBoth)
        val btnShowInfo    = view.findViewById<Button>(R.id.btnShowInfo)

        // Load saved values
        editUsername.setText(prefs.getUsername())
        switchDarkMode.isChecked = prefs.isDarkMode()

        when (prefs.getNotifTime()) {
            "Morning" -> radioMorning.isChecked = true
            "Night"   -> radioNight.isChecked   = true
            "Both"    -> radioBoth.isChecked     = true
        }

        // Save name
        btnSaveName.setOnClickListener {
            val name = editUsername.text.toString().trim()
            if (name.isEmpty()) {
                Toast.makeText(requireContext(), "Please enter a name", Toast.LENGTH_SHORT).show()
            } else {
                prefs.saveUsername(name)
                Toast.makeText(requireContext(), "Saved! Hello, $name", Toast.LENGTH_SHORT).show()
            }
        }

        // Dark mode toggle — restarts activity to apply theme everywhere
        switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            prefs.saveDarkMode(isChecked)
            val msg = if (isChecked) "Dark mode on" else "Light mode on"
            Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
            requireActivity().recreate()
        }

        // Radio group
        radioGroup.setOnCheckedChangeListener { _, checkedId ->
            val time = when (checkedId) {
                R.id.radioMorning -> "Morning"
                R.id.radioNight   -> "Night"
                R.id.radioBoth    -> "Both"
                else              -> "Morning"
            }
            prefs.saveNotifTime(time)
            Toast.makeText(requireContext(), "Saved: $time", Toast.LENGTH_SHORT).show()
        }

        // Info modal
        btnShowInfo.setOnClickListener {
            showInfoModal()
        }
    }

    private fun showInfoModal() {
        val dialogView = LayoutInflater.from(requireContext())
            .inflate(R.layout.dialog_info, null)

        val dialog = AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .setPositiveButton("Got it") { d, _ -> d.dismiss() }
            .create()

        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.show()
        dialog.getButton(AlertDialog.BUTTON_POSITIVE)
            ?.setTextColor(resources.getColor(android.R.color.white, null))
    }
}