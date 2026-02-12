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

    private val destinationList = mutableListOf<Destination>()
    private val filteredList = mutableListOf<Destination>()

    // DATA DISIMPAN DI ARRAY / LIST
    private val dataAwal = listOf(
        Destination("Gunung Bromo", "Gunung Bromo adalah gunung berapi aktif yang terkenal dengan pemandangan sunrise yang indah, lautan pasir luas, serta suasana pegunungan yang sejuk dan eksotis.\n" +
                "\n" +
                "        Lokasi:\n" +
                "        Taman Nasional Bromo Tengger Semeru, Kabupaten Probolinggo / Pasuruan / Lumajang / Malang, Jawa Timur.", R.drawable.bromo),
        Destination("Raja Ampat", "Raja Ampat merupakan surga wisata bahari Indonesia yang terkenal dengan air laut yang jernih, pulau-pulau karst yang indah, serta keanekaragaman biota laut terbaik di dunia.\n" +
                "\n" +
                "        Lokasi:\n" +
                "        Kabupaten Raja Ampat, Provinsi Papua Barat Daya, Indonesia", R.drawable.raja_ampat),
        Destination("Danau Toba", "Danau Toba adalah danau vulkanik terbesar di Indonesia yang memiliki panorama alam menakjubkan, udara sejuk, dan Pulau Samosir yang kaya akan budaya Batak.\n" +
                "\n" +
                "        Lokasi:\n" +
                "        Provinsi Sumatera Utara, Indonesia.", R.drawable.danau_toba),
        Destination("Candi Borobudur", " Candi Borobudur adalah candi Buddha terbesar di dunia yang terkenal dengan relief sejarah dan arsitektur megah. Tempat ini juga menjadi salah satu warisan budaya dunia UNESCO.\n" +
                "\n" +
                "        Lokasi:\n" +
                "        Kabupaten Magelang, Provinsi Jawa Tengah, Indonesia.", R.drawable.borobudur)
    )

    companion object {
        const val REQUEST_ADD = 100
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // AMBIL DATA DARI ARRAY
        destinationList.addAll(dataAwal)

        // tampilkan semua data awal
        filteredList.addAll(destinationList)

        val recyclerView = findViewById<RecyclerView>(R.id.rvDestination)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // adapter (TANPA EDIT)
        adapter = DestinationAdapter(filteredList)

        recyclerView.adapter = adapter

        // SEARCH
        val etSearch = findViewById<EditText>(R.id.etSearch)
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun afterTextChanged(s: Editable?) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterDestination(s.toString())
            }
        })

        // Bottom Nav
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.menu_add -> {
                    startActivityForResult(Intent(this, InfoActivity::class.java), REQUEST_ADD)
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

    // RESULT ADD (TANPA EDIT)
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode != Activity.RESULT_OK || data == null) return

        if (requestCode == REQUEST_ADD) {
            val newDestination = Destination(
                name = data.getStringExtra("nama") ?: "Destinasi Baru",
                description = data.getStringExtra("deskripsi"),
                imageResId = data.getIntExtra("foto", R.drawable.bromo)
            )

            destinationList.add(newDestination)
            filterDestination("")
        }
    }
}
