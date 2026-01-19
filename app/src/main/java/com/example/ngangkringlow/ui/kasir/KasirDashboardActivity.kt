package com.example.ngangkringlow.ui.kasir

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ngangkringlow.R
import com.example.ngangkringlow.data.database.AppDatabase
import com.example.ngangkringlow.data.entity.MenuEntity
import com.example.ngangkringlow.data.model.NotaItem
import com.example.ngangkringlow.ui.auth.LoginActivity

class KasirDashboardActivity : AppCompatActivity() {

    private lateinit var rvMenu: RecyclerView
    private lateinit var txtTotal: TextView
    private lateinit var btnHitung: Button
    private lateinit var btnLogout: Button

    private lateinit var db: AppDatabase
    private lateinit var adapter: KasirAdapter

    // INI PENGGANTI KERANJANG
    private val notaList = mutableListOf<NotaItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_kasir_dashboard)

        rvMenu = findViewById(R.id.rvMenu)
        txtTotal = findViewById(R.id.txtTotal)
        btnHitung = findViewById(R.id.btnHitung)
        btnLogout = findViewById(R.id.btnLogout)

        db = AppDatabase.getInstance(this)

        rvMenu.layoutManager = LinearLayoutManager(this)

        loadMenu()

        btnHitung.setOnClickListener {
            tampilkanNota()
        }

        btnLogout.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finishAffinity()
        }
    }

    private fun loadMenu() {
        val menuList = db.menuDao().getAllMenu()

        adapter = KasirAdapter(
            menuList,
            onPlus = { menu -> tambah(menu) },
            onMinus = { menu -> kurang(menu) }
        )

        rvMenu.adapter = adapter
    }

    private fun tambah(menu: MenuEntity) {
        val item = notaList.find { it.id == menu.id }

        if (item == null) {
            notaList.add(
                NotaItem(
                    id = menu.id,
                    nama = menu.nama,
                    harga = menu.harga,
                    qty = 1
                )
            )
        } else {
            item.qty++
        }

        updateTotal()
    }

    private fun kurang(menu: MenuEntity) {
        val item = notaList.find { it.id == menu.id } ?: return

        item.qty--
        if (item.qty <= 0) notaList.remove(item)

        updateTotal()
    }

    private fun updateTotal() {
        val total = notaList.sumOf { it.harga * it.qty }
        txtTotal.text = "Total: Rp $total"
    }

    private fun tampilkanNota() {
        if (notaList.isEmpty()) {
            AlertDialog.Builder(this)
                .setMessage("Belum ada item")
                .setPositiveButton("OK", null)
                .show()
            return
        }

        val nota = StringBuilder()
        var total = 0

        notaList.forEach {
            val subtotal = it.harga * it.qty
            total += subtotal
            nota.append("${it.nama} x${it.qty} = Rp $subtotal\n")
        }

        nota.append("\nTOTAL: Rp $total")

        AlertDialog.Builder(this)
            .setTitle("Nota Transaksi")
            .setMessage(nota.toString())
            .setPositiveButton("OK", null)
            .show()
    }
}
