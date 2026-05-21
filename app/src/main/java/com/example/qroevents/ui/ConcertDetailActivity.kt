package com.example.qroevents.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import coil.load
import com.example.qroevents.databinding.ActivityConcertDetailBinding
import com.example.qroevents.QroApp
import com.example.qroevents.R
import com.example.qroevents.data.AgendaItem
import com.example.qroevents.data.Concert
import kotlinx.coroutines.launch

class ConcertDetailActivity : AppCompatActivity() {

    private lateinit var b: ActivityConcertDetailBinding
    private val dao by lazy { (application as QroApp).database.concertDao() }
    private var concert: Concert? = null
    private var inAgenda = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityConcertDetailBinding.inflate(layoutInflater)
        setContentView(b.root)
        b.toolbar.setNavigationOnClickListener { finish() }

        val id = intent.getLongExtra("concertId", -1L)
        lifecycleScope.launch {
            val c = dao.getById(id) ?: run { finish(); return@launch }
            concert = c
            bind(c)
            inAgenda = dao.isInAgenda(c.id)
            updateAgendaButton()
        }

        b.btnAgenda.setOnClickListener { toggleAgenda() }
    }

    private fun bind(c: Concert) {
        b.toolbar.title = c.artist
        b.tvArtist.text = c.artist
        b.tvDate.text = "${c.date}  ${c.time}".trim()
        b.tvVenue.text = c.venue
        b.tvCity.text = c.city
        b.tvDescription.text = c.description.ifBlank { "Sin descripcion." }
        if (c.imageUrl.isNotBlank()) {
            b.imgCover.load(c.imageUrl) {
                placeholder(R.drawable.bg_placeholder)
                error(R.drawable.bg_placeholder)
            }
        } else {
            b.imgCover.setImageResource(R.drawable.bg_placeholder)
        }
    }

    private fun toggleAgenda() {
        val c = concert ?: return
        lifecycleScope.launch {
            if (inAgenda) {
                dao.removeFromAgenda(c.id)
                Toast.makeText(this@ConcertDetailActivity, "Quitado de tu agenda", Toast.LENGTH_SHORT).show()
            } else {
                dao.addToAgenda(AgendaItem(concertId = c.id))
                Toast.makeText(this@ConcertDetailActivity, "Agregado a tu agenda", Toast.LENGTH_SHORT).show()
            }
            inAgenda = !inAgenda
            updateAgendaButton()
        }
    }

    private fun updateAgendaButton() {
        b.btnAgenda.text = if (inAgenda) "Quitar de mi agenda" else "Agregar a mi agenda"
    }
}
