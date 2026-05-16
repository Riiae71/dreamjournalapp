package com.example.dreamjournal

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class JournalFragment : Fragment() {

    private lateinit var storage: DreamStorage
    private lateinit var adapter: DreamAdapter
    private lateinit var recycler: RecyclerView
    private lateinit var emptyState: LinearLayout
    private lateinit var txtCount: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_journal, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Apply theme
        val prefs = PreferencesHelper(requireContext())
        val bgColor = if (prefs.isDarkMode()) 0xFF0a0a2e.toInt() else 0xFFf0eeff.toInt()
        view.setBackgroundColor(bgColor)

        storage    = DreamStorage(requireContext())
        recycler   = view.findViewById(R.id.recyclerDreams)
        emptyState = view.findViewById(R.id.emptyState)
        txtCount   = view.findViewById(R.id.txtDreamCount)

        loadDreams()
    }

    override fun onResume() {
        super.onResume()
        loadDreams()
    }

    private fun loadDreams() {
        val dreams = DreamStorage(requireContext()).loadAllDreams().toMutableList()

        if (dreams.isEmpty()) {
            emptyState.visibility = View.VISIBLE
            recycler.visibility   = View.GONE
            txtCount.text = "0 dreams recorded"
        } else {
            emptyState.visibility = View.GONE
            recycler.visibility   = View.VISIBLE
            txtCount.text = "${dreams.size} dream${if (dreams.size == 1) "" else "s"} recorded"
        }

        adapter = DreamAdapter(
            dreams,
            onCardClick   = { dream -> showDreamDetail(dream) },
            onDeleteClick = { dream -> confirmDelete(dream) }
        )

        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = adapter
    }

    private fun showDreamDetail(dream: Dream) {
        val dialogView = LayoutInflater.from(requireContext())
            .inflate(R.layout.dialog_dream_detail, null)

        dialogView.findViewById<TextView>(R.id.txtDetailTitle).text   = dream.title
        dialogView.findViewById<TextView>(R.id.txtDetailDate).text    = dream.date
        dialogView.findViewById<TextView>(R.id.txtDetailBody).text    = dream.text
        dialogView.findViewById<TextView>(R.id.txtDetailSymbols).text =
            if (dream.symbols.isEmpty()) "No symbols detected" else dream.symbols

        AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .setPositiveButton("Close") { d, _ -> d.dismiss() }
            .create()
            .also {
                it.window?.setBackgroundDrawableResource(android.R.color.transparent)
                it.show()
                it.getButton(AlertDialog.BUTTON_POSITIVE)
                    ?.setTextColor(resources.getColor(android.R.color.white, null))
            }
    }

    private fun confirmDelete(dream: Dream) {
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Dream?")
            .setMessage("\"${dream.title}\" will be permanently removed.")
            .setPositiveButton("Delete") { _, _ ->
                DreamStorage(requireContext()).deleteDream(dream.id)
                adapter.removeDream(dream)
                updateCount()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun updateCount() {
        val count = DreamStorage(requireContext()).loadAllDreams().size
        txtCount.text = "$count dream${if (count == 1) "" else "s"} recorded"
        if (count == 0) {
            emptyState.visibility = View.VISIBLE
            recycler.visibility   = View.GONE
        }
    }
}