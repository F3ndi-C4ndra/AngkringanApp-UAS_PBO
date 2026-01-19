package com.example.ngangkringlow.ui.admin

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ngangkringlow.R
import com.example.ngangkringlow.data.entity.MenuEntity

class MenuAdapter(
    private val list: List<MenuEntity>,
    private val onEdit: (MenuEntity) -> Unit,
    private val onDelete: (MenuEntity) -> Unit
) : RecyclerView.Adapter<MenuAdapter.ViewHolder>() {

    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val txtNama: TextView = v.findViewById(R.id.txtNama)
        val txtHarga: TextView = v.findViewById(R.id.txtHarga)
        val btnEdit: ImageButton = v.findViewById(R.id.btnEdit)
        val btnDelete: ImageButton = v.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_menu_admin, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val menu = list[position]
        holder.txtNama.text = menu.nama
        holder.txtHarga.text = "Rp ${menu.harga}"

        holder.btnEdit.setOnClickListener { onEdit(menu) }
        holder.btnDelete.setOnClickListener { onDelete(menu) }
    }

    override fun getItemCount() = list.size
}
