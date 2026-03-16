package com.example.tipsapp

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class TipViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val cardView: CardView = itemView.findViewById(R.id.cardView)
    val ivImage: ImageView = itemView.findViewById(R.id.ivTipImage)
    val tvDay: TextView = itemView.findViewById(R.id.tvDayNumber)
    val tvTitle: TextView = itemView.findViewById(R.id.tvTipTitle)
    val tvDescription: TextView = itemView.findViewById(R.id.tvTipDescription)
}