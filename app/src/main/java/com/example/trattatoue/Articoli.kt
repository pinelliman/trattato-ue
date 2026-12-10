package com.example.trattatoue

data class Articolo(val numero: Int, val testo: String)

object ElencoArticoli {

    val articoli: List<Articolo> = ArticoliParte1.articoli + ArticoliParte2.articoli
}
