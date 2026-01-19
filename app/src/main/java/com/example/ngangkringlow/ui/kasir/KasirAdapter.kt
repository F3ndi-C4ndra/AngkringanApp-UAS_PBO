package com.example.ngangkringlow.ui.kasir

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ngangkringlow.R
import com.example.ngangkringlow.data.entity.MenuEntity

class KasirAdapter(
    private val menuList: List<MenuEntity>,
    private val onPlus: (MenuEntity) -> Unit,
    private val onMinus: (MenuEntity) -> Unit
) : RecyclerView.Adapter<KasirAdapter.VH>() {

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val nama: TextView = v.findViewById(R.id.txtNama)
        val harga: TextView = v.findViewById(R.id.txtHarga)
        val stok: TextView = v.findViewById(R.id.txtStok)
        val plus: Button = v.findViewById(R.id.btnPlus)
        val minus: Button = v.findViewById(R.id.btnMinus)
    }

    override fun onCreateViewHolder(p: ViewGroup, v: Int): VH {
        val view = LayoutInflater.from(p.context)
            .inflate(R.layout.item_menu_kasir, p, false)
        return VH(view)
    }

    override fun onBindViewHolder(h: VH, i: Int) {
        val m = menuList[i]
        h.nama.text = m.nama
        h.harga.text = "Rp ${m.harga}"
        h.stok.text = "Stok: ${m.stok}"

        h.plus.setOnClickListener { onPlus(m) }
        h.minus.setOnClickListener { onMinus(m) }
    }

    override fun getItemCount() = menuList.size
}
