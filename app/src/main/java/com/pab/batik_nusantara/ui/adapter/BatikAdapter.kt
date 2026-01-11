package com.pab.batik_nusantara.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.pab.batik_nusantara.R
import com.pab.batik_nusantara.data.models.BatikEntity

class BatikAdapter(private val onItemClick: (BatikEntity) -> Unit) :
    RecyclerView.Adapter<BatikAdapter.ViewHolder>() {
    private var list = listOf<BatikEntity>()

    fun setData(newList: List<BatikEntity>) {
        list = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_card, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.tvTitle.text = item.nama

        if (item.imgResource != 0) {
            holder.imgBatik.setImageResource(item.imgResource)
        } else {
            holder.imgBatik.setImageResource(R.drawable.ic_launcher_background)
        }

        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }

    override fun getItemCount() = list.size

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView = view.findViewById(R.id.tvCardTitle)
        val imgBatik: ImageView = view.findViewById(R.id.imageBatik)
    }
}