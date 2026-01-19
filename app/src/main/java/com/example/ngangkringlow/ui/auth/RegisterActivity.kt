package com.example.ngangkringlow.ui.auth

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.ngangkringlow.R
import com.example.ngangkringlow.data.database.AppDatabase
import com.example.ngangkringlow.data.entity.UserEntity
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val spinnerRole = findViewById<Spinner>(R.id.spinnerRole)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        spinnerRole.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            arrayOf("admin", "kasir")
        )

        val db = AppDatabase.getInstance(this)

        btnRegister.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val role = spinnerRole.selectedItem.toString()

            if (username.isEmpty() || password.isEmpty()) {
                toast("Semua field wajib diisi")
                return@setOnClickListener
            }

            lifecycleScope.launch {
                val count = db.userDao().countUsername(username)
                if (count > 0) {
                    toast("Username sudah digunakan")
                } else {
                    db.userDao().register(
                        UserEntity(
                            username = username,
                            password = password,
                            role = role
                        )
                    )
                    toast("Register berhasil")
                    finish()
                }
            }
        }
    }

    private fun toast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
