package com.example.qroevents.data


object SeedData {

    private val initial = listOf(
        Concert(
            artist = "Paulo Londra",
            date = "2026-05-07",
            time = "21:00",
            venue = "Auditorio Josefa Ortiz de Dominguez",
            city = "Santiago de Queretaro",
            description = "Paulo Londra en concierto, parte de su gira internacional.",
            imageUrl = "https://cdn.eticket.mx/imagenes/imgeventos/260217130858552_estelar_etsLondra.jpg"
        ),
        Concert(
            artist = "Chayanne",
            date = "2026-05-09",
            time = "21:00",
            venue = "Infield del Autodromo de Queretaro",
            city = "El Marques",
            description = "Bailemos Otra Vez Tour, una noche inolvidable.",
            imageUrl = "https://images.unsplash.com/photo-1501281668745-f7f57925c3b4?w=800"
        ),
        Concert(
            artist = "Alex Ubago",
            date = "2026-05-15",
            time = "21:00",
            venue = "Auditorio Josefa Ortiz de Dominguez",
            city = "Santiago de Queretaro",
            description = "Alex Ubago en gira acustica.",
            imageUrl = "https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=800"
        ),
        Concert(
            artist = "La Burra Arisca",
            date = "2026-05-07",
            time = "20:00",
            venue = "Teatro Experimental del Teatro Metropolitano",
            city = "Santiago de Queretaro",
            description = "Lo que hemos aprendido con la edad.",
            imageUrl = "https://cdn.eticket.mx/imagenes/imgeventos/260401175511314_estelar_estBurra.jpg"
        ),
        Concert(
            artist = "Festival Corona Capital Queretaro",
            date = "2026-06-13",
            time = "14:00",
            venue = "Parque Bicentenario",
            city = "El Marques",
            description = "Festival con artistas internacionales y nacionales.",
            imageUrl = "https://images.unsplash.com/photo-1459749411175-04bf5292ceea?w=800"
        ),
        Concert(
            artist = "Caifanes",
            date = "2026-07-04",
            time = "21:00",
            venue = "Estadio Corregidora",
            city = "Santiago de Queretaro",
            description = "Caifanes regresa a Queretaro con sus grandes exitos.",
            imageUrl = "https://images.unsplash.com/photo-1470229722913-7c0e2dbbafd3?w=800"
        )
    )

    suspend fun seedIfEmpty(dao: ConcertDao) {
        if (dao.count() == 0) {
            initial.forEach { dao.insert(it) }
        }
    }
}
