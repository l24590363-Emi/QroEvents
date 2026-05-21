package com.example.qroevents.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.qroevents.QroApp
import com.example.qroevents.data.Concert
import com.example.qroevents.databinding.ActivityAdminBinding
import com.example.qroevents.databinding.ActivityAdminEditBinding
import kotlinx.coroutines.launch

class AdminEditActivity : AppCompatActivity() {

    private lateinit var b: ActivityAdminEditBinding
    private val dao by lazy { (application as QroApp).database.concertDao()}
    private var existing: Concert? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityAdminEditBinding.inflate(layoutInflater)
        setContentView(b.root)

        val id = intent.getLongExtra("concertId", -1L)
        if (id > 0) {
            lifecycleScope.launch {
                existing = dao.getById(id)
                existing?.let { fill(it) }
                b.toolbar.title = "Editar concierto"
            }
        } else {
            b.toolbar.title = "Nuevo concierto"
        }
        b.toolbar.setNavigationOnClickListener { finish() }

        b.btnSave.setOnClickListener { save() }
    }

    private fun fill(c: Concert) {
        b.etArtist.setText(c.artist)
        b.etDate.setText(c.date)
        b.etTime.setText(c.time)
        b.etVenue.setText(c.venue)
        b.etCity.setText(c.city)
        b.etDescription.setText(c.description)
        b.etImage.setText(c.imageUrl)
    }

    private fun save() {
        val artist = b.etArtist.text.toString().trim()
        val date = b.etDate.text.toString().trim()
        val venue = b.etVenue.text.toString().trim()
        val city = b.etCity.text.toString().trim()
        if (artist.isEmpty() || date.isEmpty() || venue.isEmpty() || city.isEmpty()) {
            Toast.makeText(this, "Completa los campos obligatorios", Toast.LENGTH_SHORT).show()
            return
        }
        val c = (existing ?: Concert(artist = "", date = "", venue = "", city = "")).copy(
            artist = artist,
            date = date,
            time = b.etTime.text.toString().trim(),
            venue = venue,
            city = city,
            description = b.etDescription.text.toString().trim(),
            imageUrl = b.etImage.text.toString().trim()
        )
        lifecycleScope.launch {
            if (existing == null) dao.insert(c) else dao.update(c)
            Toast.makeText(this@AdminEditActivity, "Guardado", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
