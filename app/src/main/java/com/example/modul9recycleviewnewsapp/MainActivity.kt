package com.example.modul9recycleviewnewsapp

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var highlightRecyclerView: RecyclerView
    private lateinit var listRecyclerView: RecyclerView
    private lateinit var highlightNewsAdapter: NewsAdapter
    private lateinit var listNewsAdapter: NewsAdapter
    private var highlightNewsData = ArrayList<News>()
    private var listNewsData = ArrayList<News>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val mainView = findViewById<View>(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Initialize highlight news RecyclerView
        highlightRecyclerView = findViewById(R.id.rv_highlight_news)
        highlightRecyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        // Initialize list news RecyclerView
        listRecyclerView = findViewById(R.id.rv_list_news)
        listRecyclerView.layoutManager = GridLayoutManager(this, 2)

        // Prepare data and set adapters
        prepareNewsData()
        highlightNewsAdapter = NewsAdapter(highlightNewsData)
        listNewsAdapter = NewsAdapter(listNewsData)

        highlightRecyclerView.adapter = highlightNewsAdapter
        listRecyclerView.adapter = listNewsAdapter
    }

    private fun prepareNewsData() {
        // Clear previous data
        highlightNewsData.clear()
        listNewsData.clear()

        // Add highlight news (using local drawables)
        highlightNewsData.add(
            News(
                "NVIDIA Kalahkan Microsoft dan Apple, Jadi Perusahaan Paling Berharga di Dunia",
                R.drawable.foto1, // Menggunakan gambar dari drawable
                NewsAdapter.VIEW_TYPE_HIGHLIGHT
            )
        )
        highlightNewsData.add(
            News(
                "OpenAI Tunda Peluncuran Fitur Suara Baru Mirip 'Her'",
                R.drawable.foto2, // Menggunakan gambar dari drawable
                NewsAdapter.VIEW_TYPE_HIGHLIGHT
            )
        )

        // Add list news (using URLs and local drawables)
        listNewsData.add(
            News(
                "Boeing Starliner Berhasil Mendarat di Bumi Setelah Isu Kebocoran Helium",
                R.drawable.foto4, // Menggunakan gambar dari drawable
                NewsAdapter.VIEW_TYPE_LIST
            )
        )
        listNewsData.add(
            News(
                "Studi: Polusi Udara Tingkatkan Risiko Serangan Jantung dalam Satu Jam",
                R.drawable.foto4, // Menggunakan gambar dari drawable
                NewsAdapter.VIEW_TYPE_LIST
            )
        )
        listNewsData.add(
            News(
                "Kendrick Lamar dan Drake Dominasi Nominasi BET Awards 2024",
                R.drawable.foto4, // Menggunakan gambar dari drawable
                NewsAdapter.VIEW_TYPE_LIST
            )
        )
        listNewsData.add(
            News(
                "Euro 2024: Timnas Inggris Hadapi Tantangan Berat di Babak Grup",
                R.drawable.foto4, // Menggunakan gambar dari drawable
                NewsAdapter.VIEW_TYPE_LIST
            )
        )
        listNewsData.add(
            News(
                "AnTuTu Rilis Daftar HP Terkencang Juni 2024, Siapa Juaranya?",
                R.drawable.foto4, // Menggunakan gambar dari drawable
                NewsAdapter.VIEW_TYPE_LIST
            )
        )
        listNewsData.add(
            News(
                "Tips Fotografi Ponsel: Cara Mengambil Foto Malam Hari yang Jernih",
                R.drawable.foto4, // Menggunakan gambar dari drawable
                NewsAdapter.VIEW_TYPE_LIST
            )
        )
    }
}
