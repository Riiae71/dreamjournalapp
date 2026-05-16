package com.example.dreamjournal

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// An Adapter is a bridge between a data list and the visual list on screen
class DreamAdapter(
    private val dreams: MutableList<Dream>,
    private val onCardClick: (Dream) -> Unit,   // called when card is tapped
    private val onDeleteClick: (Dream) -> Unit  // called when delete is tapped
) : RecyclerView.Adapter<DreamAdapter.DreamViewHolder>() {

    // ViewHolder holds references to one card's views
    inner class DreamViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtTitle:   TextView = itemView.findViewById(R.id.txtCardTitle)
        val txtDate:    TextView = itemView.findViewById(R.id.txtCardDate)
        val txtPreview: TextView = itemView.findViewById(R.id.txtCardPreview)
        val txtSymbols: TextView = itemView.findViewById(R.id.txtCardSymbols)
        val btnDelete:  TextView = itemView.findViewById(R.id.btnDelete)
    }

    // Called to create a new card view
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DreamViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dream_card, parent, false)
        return DreamViewHolder(view)
    }

    // Called to fill each card with data
    override fun onBindViewHolder(holder: DreamViewHolder, position: Int) {
        val dream = dreams[position]

        holder.txtTitle.text   = "🌙 ${dream.title}"
        holder.txtDate.text    = dream.date
        holder.txtPreview.text = dream.text
        holder.txtSymbols.text = if (dream.symbols.isEmpty()) "No symbols detected"
        else dream.symbols

        // Tap the card → open full detail
        holder.itemView.setOnClickListener { onCardClick(dream) }

        // Tap delete → remove this dream
        holder.btnDelete.setOnClickListener { onDeleteClick(dream) }
    }

    override fun getItemCount(): Int = dreams.size

    // Remove a dream from the visible list and refresh
    fun removeDream(dream: Dream) {
        val index = dreams.indexOfFirst { it.id == dream.id }
        if (index != -1) {
            dreams.removeAt(index)
            notifyItemRemoved(index) // smooth animation
        }
    }
}