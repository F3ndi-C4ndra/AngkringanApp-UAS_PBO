package com.example.ngangkringlow.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.ngangkringlow.R
import com.example.ngangkringlow.data.database.AppDatabase
import com.example.ngangkringlow.ui.admin.AdminDashboardActivity
import com.example.ngangkringlow.ui.kasir.KasirDashboardActivity
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvRegister = findViewById<TextView>(R.id.tvRegister)

        val db = AppDatabase.getInstance(this)

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (username.isEmpty() || password.isEmpty()) {
                toast("Username dan password wajib diisi")
                return@setOnClickListener
            }

            lifecycleScope.launch {
                val user = db.userDao().login(username, password)
                if (user != null) {
                    val intent = if (user.role == "admin") {
                        Intent(this@LoginActivity, AdminDashboardActivity::class.java)
                    } else {
                        Intent(this@LoginActivity, KasirDashboardActivity::class.java)
                    }
                    startActivity(intent)
                    finish()
                } else {
                    toast("Login gagal")
                }
            }
        }

        tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun toast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
