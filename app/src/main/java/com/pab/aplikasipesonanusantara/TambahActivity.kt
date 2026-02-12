package com.pab.aplikasipesonanusantara

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class TambahActivity : AppCompatActivity() {

    private lateinit var edtNama: EditText
    private lateinit var edtDeskripsi: EditText
    private lateinit var btnSimpan: Button
    private lateinit var btnPilihFoto: Button
    private lateinit var imgPreview: ImageView

    private var selectedImageUri: Uri? = null

    companion object {
        const val REQUEST_PICK_IMAGE = 200
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tambah)

        // Inisialisasi View
        edtNama = findViewById(R.id.edtNamaWisata)
        edtDeskripsi = findViewById(R.id.edtDeskripsi)
        btnSimpan = findViewById(R.id.btnSimpan)
        btnPilihFoto = findViewById(R.id.btnPilihFoto)
        imgPreview = findViewById(R.id.imgPreview)

        // Klik tombol Pilih Foto
        btnPilihFoto.setOnClickListener {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                type = "image/*"
                addCategory(Intent.CATEGORY_OPENABLE)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                addFlags(Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
            }
            startActivityForResult(intent, REQUEST_PICK_IMAGE)

        }

        // Klik tombol Simpan
        btnSimpan.setOnClickListener {
            val nama = edtNama.text.toString().trim()
            val deskripsi = edtDeskripsi.text.toString().trim()

            if (nama.isEmpty() || deskripsi.isEmpty()) {
                Toast.makeText(this, "Nama dan deskripsi tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val resultIntent = Intent().apply {
                putExtra("nama", nama)
                putExtra("deskripsi", deskripsi)

                if (selectedImageUri != null) {
                    putExtra("fotoUri", selectedImageUri.toString())
                } else {
                    putExtra("foto", R.drawable.bromo) // 🔥 DEFAULT WAJIB
                }
            }

            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }

    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == REQUEST_PICK_IMAGE &&
            resultCode == Activity.RESULT_OK &&
            data?.data != null
        ) {
            selectedImageUri = data.data

            contentResolver.takePersistableUriPermission(
                selectedImageUri!!,
                Intent.FLAG_GRANT_READ_URI_PERMISSION
            )

            imgPreview.setImageURI(selectedImageUri)
        }
    }
}
