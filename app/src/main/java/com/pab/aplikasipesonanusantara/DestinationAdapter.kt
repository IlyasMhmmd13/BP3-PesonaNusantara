package com.pab.aplikasipesonanusantara

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import android.content.Intent
import androidx.core.net.toUri

class DestinationAdapter(
    private val list: MutableList<Destination>,
    private val onEditClick: (position: Int) -> Unit
) : RecyclerView.Adapter<DestinationAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgDestination)
        val name: TextView = view.findViewById(R.id.txtName)
        val btnEdit: Button = view.findViewById(R.id.btnEdit)
        val btnDelete: Button = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_destination, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.name.text = item.name

        // 🔑 FIX SMART CAST (PAKAI VARIABEL LOKAL)
        val imageUri = item.imageUri
        val imageResId = item.imageResId

        when {
            imageUri != null -> {
                try {
                    holder.img.setImageURI(Uri.parse(imageUri))
                } catch (e: Exception) {
                    // fallback jika URI bermasalah
                    holder.img.setImageResource(R.drawable.bromo)
                }
            }
            imageResId != null -> {
                holder.img.setImageResource(imageResId)
            }
            else -> {
                holder.img.setImageResource(R.drawable.bromo)
            }
        }


        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetailActivity::class.java)

            intent.putExtra("nama", item.name)
            intent.putExtra("deskripsi", item.description ?: "")

            if (item.imageUri != null) {
                intent.putExtra("fotoUri", item.imageUri)
            } else {
                intent.putExtra("foto", item.imageResId ?: R.drawable.bromo)
            }

            context.startActivity(intent)
        }

        holder.btnEdit.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                onEditClick(pos)
            }
        }

        holder.btnDelete.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                list.removeAt(pos)
                notifyItemRemoved(pos)
                notifyItemRangeChanged(pos, list.size)
            }
        }
    }

    override fun getItemCount(): Int = list.size
}
