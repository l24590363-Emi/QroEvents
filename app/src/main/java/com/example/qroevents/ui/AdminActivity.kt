package com.example.qroevents.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.qroevents.QroApp
import com.example.qroevents.data.Concert
import com.example.qroevents.databinding.ActivityAdminBinding
import kotlinx.coroutines.launch



class AdminActivity : AppCompatActivity() {

    private lateinit var b: ActivityAdminBinding
    private val dao by lazy { (application as QroApp).database.concertDao()}

    private lateinit var adapter: ConcertAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityAdminBinding.inflate(layoutInflater)
        setContentView(b.root)

        adapter = ConcertAdapter(
            onClick = { c -> openEditor(c) },
            onLongClick = { c -> confirmDelete(c) },
            showAdminBadge = true
        )
        b.rv.layoutManager = LinearLayoutManager(this)
        b.rv.adapter = adapter

        b.fabAdd.setOnClickListener { openEditor(null) }
    }

    override fun onResume() {
        super.onResume()
        refresh()
    }

    private fun refresh() {
        lifecycleScope.launch {
            val data = dao.getAll()
            adapter.submit(data)
            b.tvEmpty.visibility = if (data.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
        }
    }

    private fun openEditor(c: Concert?) {
        val i = Intent(this, AdminEditActivity::class.java)
        if (c != null) i.putExtra("concertId", c.id)
        startActivity(i)
    }

    private fun confirmDelete(c: Concert) {
        AlertDialog.Builder(this)
            .setTitle("Eliminar concierto")
            .setMessage("Eliminar \"${c.artist}\" del catalogo?")
            .setPositiveButton("Eliminar") { _, _ ->
                lifecycleScope.launch {
                    dao.delete(c)
                    refresh()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
