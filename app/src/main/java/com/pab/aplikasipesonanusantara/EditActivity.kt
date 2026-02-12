package com.pab.aplikasipesonanusantara

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class EditActivity : AppCompatActivity() {

    private lateinit var edtNama: EditText
    private lateinit var edtDeskripsi: EditText
    private lateinit var imgPreview: ImageView
    private lateinit var btnUpdate: Button
    private lateinit var btnGantiFoto: Button

    private var position = -1
    private var drawableId: Int? = null
    private var selectedImageUri: Uri? = null

    companion object {
        const val REQUEST_PICK_IMAGE = 200
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit)

        edtNama = findViewById(R.id.edtNamaWisata)
        edtDeskripsi = findViewById(R.id.edtDeskripsi)
        imgPreview = findViewById(R.id.imgPreview)
        btnUpdate = findViewById(R.id.btnUpdate)
        btnGantiFoto = findViewById(R.id.btnGantiFoto)

        position = intent.getIntExtra("position", -1)
        if (position == -1) finish()

        edtNama.setText(intent.getStringExtra("nama") ?: "")
        edtDeskripsi.setText(intent.getStringExtra("deskripsi") ?: "")

        val fotoUriString = intent.getStringExtra("fotoUri")
        if (fotoUriString != null) {
            selectedImageUri = Uri.parse(fotoUriString)
            imgPreview.setImageURI(selectedImageUri)
        } else {
            drawableId = intent.getIntExtra("foto", R.drawable.bromo)
            imgPreview.setImageResource(drawableId!!)
        }

        // 🔥 INI YANG WAJIB
        btnGantiFoto.setOnClickListener {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                type = "image/*"
                addCategory(Intent.CATEGORY_OPENABLE)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                addFlags(Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
            }
            startActivityForResult(intent, REQUEST_PICK_IMAGE)
        }

        btnUpdate.setOnClickListener {
            val resultIntent = Intent().apply {
                putExtra("position", position)
                putExtra("nama", edtNama.text.toString())
                putExtra("deskripsi", edtDeskripsi.text.toString())

                if (selectedImageUri != null) {
                    putExtra("fotoUri", selectedImageUri.toString())
                } else if (drawableId != null) {
                    putExtra("foto", drawableId!!)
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
