package com.example.self_practice_001

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// A grid item is EITHER a floor header OR a flat square
sealed class GridItem {
    data class Header(val text: String) : GridItem()   // "Floor 1"
    data class Flat(val number: Int) : GridItem()       // 1, 2, 3, 4
}

class FlatAdapter(private val items: List<GridItem>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        const val TYPE_HEADER = 0
        const val TYPE_FLAT = 1
    }

    // ViewHolder for a floor header
    class HeaderViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val headerText: TextView = view.findViewById(R.id.headerText)
    }

    // ViewHolder for a flat square
    class CellViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val cellText: TextView = view.findViewById(R.id.cellText)
    }

    // Tell the RecyclerView which type each position is
    override fun getItemViewType(position: Int): Int {
        return when (items[position]) {
            is GridItem.Header -> TYPE_HEADER
            is GridItem.Flat -> TYPE_FLAT
        }
    }

    // Inflate the correct layout for each type
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == TYPE_HEADER) {
            HeaderViewHolder(inflater.inflate(R.layout.header_floor, parent, false))
        } else {
            CellViewHolder(inflater.inflate(R.layout.cell_flat, parent, false))
        }
    }

    override fun getItemCount(): Int = items.size

    // Fill in each item depending on its type
    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = items[position]
        if (holder is HeaderViewHolder && item is GridItem.Header) {
            holder.headerText.text = item.text
        } else if (holder is CellViewHolder && item is GridItem.Flat) {
            holder.cellText.text = item.number.toString()
        }
    }
}
