package com.example.ngangkringlow.ui.admin

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.ngangkringlow.R
import com.example.ngangkringlow.data.database.AppDatabase
import com.example.ngangkringlow.data.entity.MenuEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MenuFormActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var etHarga: EditText
    private lateinit var etStok: EditText
    private lateinit var btnSimpan: Button

    private lateinit var db: AppDatabase
    private var menuId = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu_form)

        etNama = findViewById(R.id.etNama)
        etHarga = findViewById(R.id.etHarga)
        etStok = findViewById(R.id.etStok)
        btnSimpan = findViewById(R.id.btnSimpanMenu)

        db = AppDatabase.getInstance(this)
        menuId = intent.getIntExtra("MENU_ID", 0)

        if (menuId != 0) {
            loadMenuData()
        }

        btnSimpan.setOnClickListener {
            simpanMenu()
        }
    }

    private fun loadMenuData() {
        lifecycleScope.launch {
            val menu = withContext(Dispatchers.IO) {
                db.menuDao().getMenuById(menuId)
            }

            menu?.let {
                etNama.setText(it.nama)
                etHarga.setText(it.harga.toString())
                etStok.setText(it.stok.toString())
            }
        }
    }

    private fun simpanMenu() {
        val nama = etNama.text.toString()
        val harga = etHarga.text.toString().toIntOrNull() ?: 0
        val stok = etStok.text.toString().toIntOrNull() ?: 0

        lifecycleScope.launch(Dispatchers.IO) {
            if (menuId == 0) {
                db.menuDao().insert(
                    MenuEntity(
                        nama = nama,
                        harga = harga,
                        stok = stok
                    )
                )
            } else {
                db.menuDao().update(
                    MenuEntity(
                        id = menuId,
                        nama = nama,
                        harga = harga,
                        stok = stok
                    )
                )
            }
            withContext(Dispatchers.Main) {
                finish()
            }
        }
    }
}
