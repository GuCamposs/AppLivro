package com.example.apptelas

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SegundaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_segunda)

        val txtResultadoTitulo = findViewById<TextView>(R.id.txtResultadoTitulo)
        val txtResultadoAutor = findViewById<TextView>(R.id.txtResultadoAutor)
        val txtResultadoAno = findViewById<TextView>(R.id.txtResultadoAno)
        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        val tituloRecebido = intent.getStringExtra("TITULO_LIVRO")
        val autorRecebido = intent.getStringExtra("AUTOR_LIVRO")
        val anoRecebido = intent.getStringExtra("ANO_LIVRO")

        txtResultadoTitulo.text = "Título: $tituloRecebido"
        txtResultadoAutor.text = "Autor: $autorRecebido"
        txtResultadoAno.text = "Ano: $anoRecebido"

        btnVoltar.setOnClickListener {
            finish()
        }
    }
}