package com.rio.dewata.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.rio.dewata.R
import com.rio.dewata.model.Destination

class DestinationAdapter(
    private val destinations: List<Destination>,
    private val onItemClick: (Destination) -> Unit
) : RecyclerView.Adapter<DestinationAdapter.DestinationViewHolder>() {

    class DestinationViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.destinationImage)
        val nameTextView: TextView = itemView.findViewById(R.id.destinationName)
        val descTextView: TextView = itemView.findViewById(R.id.destinationDescription)
        val cardView: View = itemView.findViewById(R.id.cardView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DestinationViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_destination, parent, false)
        return DestinationViewHolder(view)
    }

    override fun onBindViewHolder(holder: DestinationViewHolder, position: Int) {
        val destination = destinations[position]

        holder.nameTextView.text = destination.name
        holder.descTextView.text = destination.description

        destination.imageResId?.let { resId ->
            Glide.with(holder.itemView.context)
                .load(resId)
                .placeholder(R.drawable.ic_placeholder)
                .error(R.drawable.ic_error)
                .into(holder.imageView)
        } ?: run {
            holder.imageView.setImageResource(R.drawable.ic_placeholder)
        }

        // Set click listener
        holder.cardView.setOnClickListener {
            onItemClick(destination)
        }
    }

    override fun getItemCount(): Int = destinations.size
}