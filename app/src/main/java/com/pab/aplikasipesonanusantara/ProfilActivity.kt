package com.pab.aplikasipesonanusantara

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProfilActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        val btnLogout = findViewById<TextView>(R.id.txtLogout)

        // Aktifkan menu profile
        bottomNav.selectedItemId = R.id.menu_profile

        // Navigasi Bottom Menu
        bottomNav.setOnItemSelectedListener {
            when (it.itemId) {

                R.id.menu_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    finish()
                    true
                }

                R.id.menu_add -> {
                    startActivity(Intent(this, TambahActivity::class.java))
                    true
                }

                R.id.menu_profile -> true

                else -> false
            }
        }

        // LOGOUT
        btnLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
