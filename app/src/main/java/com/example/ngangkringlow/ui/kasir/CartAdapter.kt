package com.example.ngangkringlow.ui.kasir

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ngangkringlow.R
import com.example.ngangkringlow.data.entity.MenuEntity

class CartAdapter(
    private val list: List<MenuEntity>
) : RecyclerView.Adapter<CartAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtNama: TextView = view.findViewById(R.id.txtNamaCart)
        val txtHarga: TextView = view.findViewById(R.id.txtHargaCart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val menu = list[position]
        holder.txtNama.text = menu.nama
        holder.txtHarga.text = "Rp ${menu.harga}"
    }
}
