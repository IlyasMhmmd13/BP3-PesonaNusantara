package com.pab.aplikasipesonanusantara

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val edtFirstName = findViewById<EditText>(R.id.edtFirstName)
        val edtLastName = findViewById<EditText>(R.id.edtLastName)
        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val btnSignup = findViewById<Button>(R.id.btnSignup)
        val txtSignin = findViewById<TextView>(R.id.txtSignin)

        btnSignup.setOnClickListener {
            val first = edtFirstName.text.toString()
            val last = edtLastName.text.toString()
            val email = edtEmail.text.toString()
            val pass = edtPassword.text.toString()

            if (first.isEmpty() || last.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Semua field wajib diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Cek email sudah ada
            val exists = UserData.users.any { it.email == email }
            if (exists) {
                Toast.makeText(this, "Email sudah terdaftar", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // SIMPAN KE ARRAY
            UserData.users.add(
                User(first, last, email, pass)
            )

            Toast.makeText(this, "Registrasi berhasil", Toast.LENGTH_SHORT).show()

            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        txtSignin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
