package com.example.dreamjournal

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.*

class DreamStorage(context: Context) {

    private val prefs = context.getSharedPreferences("DreamJournalPrefs", Context.MODE_PRIVATE)
    private val KEY_DREAMS = "saved_dreams"

    // ── Save a new dream ──────────────────────────────────────
    fun saveDream(title: String, text: String, symbols: String) {
        val dreams = loadAllDreams().toMutableList() // load existing dreams

        // Create a new Dream object
        val newDream = Dream(
            id      = System.currentTimeMillis().toString(), // unique timestamp ID
            title   = title,
            text    = text,
            symbols = symbols,
            date    = getTodayDate()
        )

        dreams.add(0, newDream) // add to the TOP of the list (newest first)
        persistDreams(dreams)   // save the updated list
    }

    // ── Load all dreams ───────────────────────────────────────
    fun loadAllDreams(): List<Dream> {
        val jsonString = prefs.getString(KEY_DREAMS, "[]") ?: "[]"
        // "[]" is an empty JSON array — default if nothing saved yet

        val jsonArray = JSONArray(jsonString)
        val dreams = mutableListOf<Dream>()

        // Loop through each item in the JSON array
        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            dreams.add(
                Dream(
                    id      = obj.getString("id"),
                    title   = obj.getString("title"),
                    text    = obj.getString("text"),
                    symbols = obj.getString("symbols"),
                    date    = obj.getString("date")
                )
            )
        }

        return dreams
    }

    // ── Delete a dream by its ID ──────────────────────────────
    fun deleteDream(id: String) {
        val updated = loadAllDreams().filter { it.id != id }
        // filter() keeps every dream EXCEPT the one with this ID
        persistDreams(updated)
    }

    // ── Private: convert list → JSON and save ─────────────────
    private fun persistDreams(dreams: List<Dream>) {
        val jsonArray = JSONArray()

        for (dream in dreams) {
            val obj = JSONObject()
            obj.put("id",      dream.id)
            obj.put("title",   dream.title)
            obj.put("text",    dream.text)
            obj.put("symbols", dream.symbols)
            obj.put("date",    dream.date)
            jsonArray.put(obj)
        }

        // Save the JSON string to SharedPreferences
        prefs.edit().putString(KEY_DREAMS, jsonArray.toString()).apply()
    }

    // ── Helper: get today's date as a readable string ─────────
    private fun getTodayDate(): String {
        val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        return sdf.format(Date())
    }
}