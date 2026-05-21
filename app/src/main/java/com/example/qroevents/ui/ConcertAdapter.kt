package com.example.qroevents.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.qroevents.R
import com.example.qroevents.data.Concert
import com.example.qroevents.databinding.ItemConcertBinding

class ConcertAdapter(
    private val onClick: (Concert) -> Unit,
    private val onLongClick: ((Concert) -> Unit)? = null,
    private val showAdminBadge: Boolean = false
) : RecyclerView.Adapter<ConcertAdapter.VH>() {

    private val items = mutableListOf<Concert>()

    fun submit(list: List<Concert>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    inner class VH(val b: ItemConcertBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemConcertBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(h: VH, position: Int) {
        val c = items[position]
        h.b.tvArtist.text = c.artist
        h.b.tvVenue.text = c.venue
        h.b.tvCity.text = c.city
        h.b.tvDate.text = "${c.date}  ${c.time}".trim()
        h.b.tvHint.text = if (showAdminBadge) "Toca para editar  ·  Mantén presionado para eliminar" else "Toca para ver detalle"
        if (c.imageUrl.isNotBlank()) {
            h.b.img.load(c.imageUrl) {
                placeholder(R.drawable.bg_placeholder)
                error(R.drawable.bg_placeholder)
                crossfade(true)
            }
        } else {
            h.b.img.setImageResource(R.drawable.bg_placeholder)
        }
        h.b.root.setOnClickListener { onClick(c) }
        h.b.root.setOnLongClickListener { onLongClick?.invoke(c); onLongClick != null }
    }

    override fun getItemCount() = items.size
}
