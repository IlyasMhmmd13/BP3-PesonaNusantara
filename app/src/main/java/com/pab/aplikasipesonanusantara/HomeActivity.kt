package com.pab.aplikasipesonanusantara

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {

    private lateinit var adapter: DestinationAdapter

    // 🔑 DATA ASLI
    private val destinationList = mutableListOf<Destination>()

    // 🔍 DATA HASIL SEARCH
    private val filteredList = mutableListOf<Destination>()

    companion object {
        const val REQUEST_ADD = 100
        const val REQUEST_EDIT = 101
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Contoh data awal
        destinationList.add(
            Destination(
                name = "Gunung Bromo",
                description = "Gunung terkenal di Jawa Timur",
                imageResId = R.drawable.bromo
            )
        )

        // Awal tampilkan semua data
        filteredList.addAll(destinationList)

        val recyclerView = findViewById<RecyclerView>(R.id.rvDestination)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = DestinationAdapter(filteredList) { position ->
            val selectedItem = filteredList[position]

            // Cari index asli di destinationList
            val realIndex = destinationList.indexOf(selectedItem)
            if (realIndex == -1) return@DestinationAdapter

            val intent = Intent(this, EditActivity::class.java)
            intent.putExtra("position", realIndex)
            intent.putExtra("nama", selectedItem.name)
            intent.putExtra("deskripsi", selectedItem.description ?: "")

            if (selectedItem.imageUri != null) {
                intent.putExtra("fotoUri", selectedItem.imageUri)
            } else {
                intent.putExtra("foto", selectedItem.imageResId ?: R.drawable.bromo)
            }

            startActivityForResult(intent, REQUEST_EDIT)
        }

        recyclerView.adapter = adapter

        // 🔍 SEARCH (EditText)
        val etSearch = findViewById<EditText>(R.id.etSearch)
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun afterTextChanged(s: Editable?) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterDestination(s.toString())
            }
        })

        // Bottom Navigation
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.menu_add -> {
                    startActivityForResult(
                        Intent(this, TambahActivity::class.java),
                        REQUEST_ADD
                    )
                    true
                }

                R.id.menu_profile -> {
                    startActivity(Intent(this, ProfilActivity::class.java))
                    true
                }

                else -> true
            }
        }
    }

    // 🔍 FUNGSI SEARCH (BEST PRACTICE)
    private fun filterDestination(keyword: String) {
        filteredList.clear()

        if (keyword.isBlank()) {
            filteredList.addAll(destinationList)
        } else {
            val key = keyword.lowercase()
            destinationList.forEach {
                if (
                    it.name.lowercase().contains(key) ||
                    (it.description?.lowercase()?.contains(key) == true)
                ) {
                    filteredList.add(it)
                }
            }
        }

        adapter.notifyDataSetChanged()
    }

    // 📥 RESULT ADD & EDIT
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode != Activity.RESULT_OK || data == null) return

        when (requestCode) {

            REQUEST_ADD -> {
                val newDestination = Destination(
                    name = data.getStringExtra("nama") ?: "Destinasi Baru",
                    description = data.getStringExtra("deskripsi"),
                    imageUri = data.getStringExtra("fotoUri"),
                    imageResId =
                        if (data.getStringExtra("fotoUri") == null)
                            data.getIntExtra("foto", R.drawable.bromo)
                        else null
                )

                destinationList.add(newDestination)
                filterDestination("") // refresh list
            }

            REQUEST_EDIT -> {
                val position = data.getIntExtra("position", -1)
                if (position !in destinationList.indices) return

                val destination = destinationList[position]
                destination.name = data.getStringExtra("nama") ?: destination.name
                destination.description = data.getStringExtra("deskripsi")

                val fotoUri = data.getStringExtra("fotoUri")
                if (fotoUri != null) {
                    destination.imageUri = fotoUri
                    destination.imageResId = null
                } else {
                    destination.imageResId =
                        data.getIntExtra("foto", destination.imageResId ?: R.drawable.bromo)
                    destination.imageUri = null
                }

                filterDestination("") // refresh list
            }
        }
    }
}
