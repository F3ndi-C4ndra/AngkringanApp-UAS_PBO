package com.example.ngangkringlow.ui.admin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ngangkringlow.R
import com.example.ngangkringlow.data.database.AppDatabase
import com.example.ngangkringlow.ui.auth.LoginActivity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AdminDashboardActivity : AppCompatActivity() {

    private lateinit var rvMenu: RecyclerView
    private lateinit var btnTambah: Button
    private lateinit var btnLogout: Button
    private lateinit var adapter: MenuAdapter
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_dashboard)

        rvMenu = findViewById(R.id.rvMenu)
        btnTambah = findViewById(R.id.btnTambah)
        btnLogout = findViewById(R.id.btnLogout)

        db = AppDatabase.getInstance(this)

        rvMenu.layoutManager = LinearLayoutManager(this)

        btnTambah.setOnClickListener {
            startActivity(Intent(this, MenuFormActivity::class.java))
        }

        btnLogout.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finishAffinity()
        }
    }

    override fun onResume() {
        super.onResume()
        loadMenu()
    }

    private fun loadMenu() {
        lifecycleScope.launch {
            val menuList = withContext(Dispatchers.IO) {
                db.menuDao().getAllMenu()
            }

            adapter = MenuAdapter(
                menuList,
                onEdit = { menu ->
                    val intent = Intent(this@AdminDashboardActivity, MenuFormActivity::class.java)
                    intent.putExtra("MENU_ID", menu.id)
                    startActivity(intent)
                },
                onDelete = { menu ->
                    AlertDialog.Builder(this@AdminDashboardActivity)
                        .setTitle("Hapus Menu")
                        .setMessage("Yakin hapus ${menu.nama}?")
                        .setPositiveButton("Hapus") { _, _ ->
                            lifecycleScope.launch(Dispatchers.IO) {
                                db.menuDao().delete(menu)
                                withContext(Dispatchers.Main) {
                                    loadMenu()
                                }
                            }
                        }
                        .setNegativeButton("Batal", null)
                        .show()
                }
            )

            rvMenu.adapter = adapter
        }
    }
}
