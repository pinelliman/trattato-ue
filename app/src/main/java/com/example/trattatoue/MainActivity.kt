package com.example.trattatoue

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {

    private var indice = 0

    private lateinit var tvNumero: TextView
    private lateinit var tvTesto: TextView
    private lateinit var scrollTesto: ScrollView
    private lateinit var btnPrecedente: Button
    private lateinit var btnSuccessivo: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvNumero = findViewById(R.id.tvNumero)
        tvTesto = findViewById(R.id.tvTesto)
        scrollTesto = findViewById(R.id.scrollTesto)
        btnPrecedente = findViewById(R.id.btnPrecedente)
        btnSuccessivo = findViewById(R.id.btnSuccessivo)

        btnPrecedente.setOnClickListener {
            if (indice > 0) {
                indice--
                mostraArticolo()
            }
        }
        btnSuccessivo.setOnClickListener {
            if (indice < ElencoArticoli.articoli.size - 1) {
                indice++
                mostraArticolo()
            }
        }

        mostraArticolo()
    }

    private fun mostraArticolo() {
        val articolo = ElencoArticoli.articoli[indice]
        tvNumero.text = getString(R.string.formato_articolo, articolo.numero, ElencoArticoli.articoli.size)
        tvTesto.text = articolo.testo
        scrollTesto.post { scrollTesto.scrollTo(0, 0) }
        btnPrecedente.isEnabled = indice > 0
        btnSuccessivo.isEnabled = indice < ElencoArticoli.articoli.size - 1
    }
}
