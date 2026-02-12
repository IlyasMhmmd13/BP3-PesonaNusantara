package com.pab.aplikasipesonanusantara

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class InfoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_info)

        val txtInstagram = findViewById<TextView>(R.id.txtInstagram)
        val txtWhatsapp = findViewById<TextView>(R.id.txtWhatsapp)

        // GANTI SESUAI PUNYA KAMU
        val igUsername = "iilysmhmd"
        val waNumber = "6282123365961" // format WA wajib pakai 62 (tanpa +)

        // Klik Instagram
        txtInstagram.setOnClickListener {
            try {
                val uri = Uri.parse("https://instagram.com/$igUsername")
                val intent = Intent(Intent.ACTION_VIEW, uri)
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(this, "Tidak bisa membuka Instagram", Toast.LENGTH_SHORT).show()
            }
        }

        // Klik WhatsApp
        txtWhatsapp.setOnClickListener {
            try {
                val uri = Uri.parse("https://wa.me/$waNumber")
                val intent = Intent(Intent.ACTION_VIEW, uri)
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(this, "Tidak bisa membuka WhatsApp", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
