package com.example.qroevents.ui


import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.qroevents.databinding.ActivityUserBinding
import com.example.qroevents.QroApp
import kotlinx.coroutines.launch

class UserActivity : AppCompatActivity() {

    private lateinit var b: ActivityUserBinding
    private val dao by lazy { (application as QroApp).database.concertDao() }
    private lateinit var adapter: ConcertAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityUserBinding.inflate(layoutInflater)
        setContentView(b.root)

        adapter = ConcertAdapter(onClick = { c ->
            val i = Intent(this, ConcertDetailActivity::class.java)
            i.putExtra("concertId", c.id)
            startActivity(i)
        })
        b.rv.layoutManager = LinearLayoutManager(this)
        b.rv.adapter = adapter

        b.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(s: CharSequence?, p1: Int, p2: Int, p3: Int) {
                load(s?.toString().orEmpty())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        b.btnAgenda.setOnClickListener {
            startActivity(Intent(this, AgendaActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        load(b.etSearch.text.toString())
    }

    private fun load(q: String) {
        lifecycleScope.launch {
            val data = if (q.isBlank()) dao.getAll() else dao.search(q.trim())
            adapter.submit(data)
            b.tvEmpty.visibility = if (data.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
        }
    }
}
