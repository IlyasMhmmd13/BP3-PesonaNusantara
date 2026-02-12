package com.pab.aplikasipesonanusantara

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri

class DetailActivity : AppCompatActivity() {

    private lateinit var imgDetail: ImageView
    private lateinit var txtNama: TextView
    private lateinit var txtDeskripsi: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        imgDetail = findViewById(R.id.imgDetail)
        txtNama = findViewById(R.id.txtNama)
        txtDeskripsi = findViewById(R.id.txtDeskripsi)

        // Ambil data dari Intent
        val nama = intent.getStringExtra("nama") ?: "Destinasi"
        val deskripsi = intent.getStringExtra("deskripsi") ?: "Belum ada deskripsi"
        val fotoUri = intent.getStringExtra("fotoUri")
        val fotoRes = intent.getIntExtra("foto", R.drawable.bromo)

        // Set data
        txtNama.text = nama
        txtDeskripsi.text = deskripsi

        if (fotoUri != null) {
            imgDetail.setImageURI(fotoUri.toUri())
        } else {
            imgDetail.setImageResource(fotoRes)
        }
    }
}
