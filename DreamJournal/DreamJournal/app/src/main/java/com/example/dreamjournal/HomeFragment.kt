package com.example.dreamjournal

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class HomeFragment : Fragment() {

    private lateinit var editTitle: EditText
    private lateinit var editDream: EditText
    private lateinit var btnAnalyse: Button
    private lateinit var btnSave: Button
    private lateinit var resultsContainer: LinearLayout
    private lateinit var txtResults: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Apply theme
        val prefs = PreferencesHelper(requireContext())
        val bgColor = if (prefs.isDarkMode()) 0xFF0a0a2e.toInt() else 0xFFf0eeff.toInt()
        view.setBackgroundColor(bgColor)

        // Connect views
        editTitle        = view.findViewById(R.id.editDreamTitle)
        editDream        = view.findViewById(R.id.editDreamText)
        btnAnalyse       = view.findViewById(R.id.btnAnalyse)
        btnSave          = view.findViewById(R.id.btnSave)
        resultsContainer = view.findViewById(R.id.resultsContainer)
        txtResults       = view.findViewById(R.id.txtSymbolResults)

        // Personalise greeting
        val subtitle = view.findViewById<TextView>(R.id.txtHomeSubtitle)
        subtitle?.text = "Good night, ${prefs.getUsername()}. What did you dream?"

        // Analyse button
        btnAnalyse.setOnClickListener {
            val dreamText = editDream.text.toString().trim()
            if (dreamText.isEmpty()) {
                Toast.makeText(requireContext(), "Please write your dream first!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val results = DreamDictionary.analyse(dreamText)
            if (results.isEmpty()) {
                txtResults.text = "No known symbols detected.\nTry words like: water, flying, snake, door, fire..."
            } else {
                val sb = StringBuilder()
                for ((word, meaning) in results) {
                    sb.append("▸ ${word.uppercase()}\n")
                    sb.append("  $meaning\n\n")
                }
                txtResults.text = sb.toString()
            }
            resultsContainer.visibility = View.VISIBLE
        }

        // Save button
        btnSave.setOnClickListener {
            val title = editTitle.text.toString().trim()
            val text  = editDream.text.toString().trim()

            if (title.isEmpty() || text.isEmpty()) {
                Toast.makeText(requireContext(), "Please add a title and dream text", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val results = DreamDictionary.analyse(text)
            val symbolSummary = if (results.isEmpty()) ""
            else results.joinToString(", ") { it.first }

            val storage = DreamStorage(requireContext())
            storage.saveDream(title, text, symbolSummary)

            editTitle.text.clear()
            editDream.text.clear()
            resultsContainer.visibility = View.GONE

            Toast.makeText(requireContext(), "Dream saved!", Toast.LENGTH_SHORT).show()
        }
    }
}