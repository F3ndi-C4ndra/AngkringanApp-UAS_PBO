package com.example.ngangkringlow

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.ngangkringlow.ui.admin.AdminDashboardActivity
import com.example.ngangkringlow.ui.auth.LoginActivity
import com.example.ngangkringlow.ui.kasir.KasirDashboardActivity
import com.example.ngangkringlow.utils.SessionManager

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val session = SessionManager(this)

        if (session.isLogin()) {
            if (session.getRole() == "ADMIN") {
                startActivity(Intent(this, AdminDashboardActivity::class.java))
            } else {
                startActivity(Intent(this, KasirDashboardActivity::class.java))
            }
        } else {
            startActivity(Intent(this, LoginActivity::class.java))
        }
        finish()
    }
}
