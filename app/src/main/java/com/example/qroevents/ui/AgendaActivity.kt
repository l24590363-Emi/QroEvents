package com.example.qroevents.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.qroevents.QroApp
import com.example.qroevents.data.Concert
import com.example.qroevents.databinding.ActivityAdminBinding
import com.example.qroevents.databinding.ActivityAgendaBinding
import kotlinx.coroutines.launch

class AgendaActivity : AppCompatActivity() {
    private lateinit var b: ActivityAgendaBinding
    private val dao by lazy { (application as QroApp).database.concertDao() }
    private lateinit var adapter: ConcertAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityAgendaBinding.inflate(layoutInflater)
        setContentView(b.root)
        b.toolbar.setNavigationOnClickListener { finish() }

        adapter = ConcertAdapter(onClick = { c ->
            val i = Intent(this, ConcertDetailActivity::class.java)
            i.putExtra("concertId", c.id)
            startActivity(i)
        })
        b.rv.layoutManager = LinearLayoutManager(this)
        b.rv.adapter = adapter
    }

    override fun onResume() {
        super.onResume()
        lifecycleScope.launch {
            val data = dao.getAgenda()
            adapter.submit(data)
            b.tvEmpty.visibility = if (data.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
        }
    }
}
