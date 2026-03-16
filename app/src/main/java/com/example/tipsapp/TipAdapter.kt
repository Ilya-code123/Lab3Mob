package com.example.tipsapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class TipAdapter(
    private val tips: List<Tip>,
    private val onItemClick: (Tip) -> Unit
) : RecyclerView.Adapter<TipViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tip, parent, false)
        return TipViewHolder(view)
    }

    override fun getItemCount() = tips.size

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        val tip = tips[position]

        holder.tvDay.text = String.format(
            holder.itemView.context.getString(R.string.day_format),
            tip.dayNumber
        )

        // Получаем заголовок по ключу из strings.xml
        val titleResId = holder.itemView.context.resources.getIdentifier(
            tip.title, "string", holder.itemView.context.packageName
        )
        holder.tvTitle.text = holder.itemView.context.getString(titleResId)

        // Получаем краткое описание по ключу из strings.xml
        val shortDescResId = holder.itemView.context.resources.getIdentifier(
            tip.shortDescription, "string", holder.itemView.context.packageName
        )
        holder.tvDescription.text = holder.itemView.context.getString(shortDescResId)

        holder.ivImage.setImageResource(tip.imageResId)

        holder.cardView.setOnClickListener {
            onItemClick(tip)
        }
    }
}