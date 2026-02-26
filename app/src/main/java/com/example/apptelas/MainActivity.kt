package com.example.apptelas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val Titulo = findViewById<EditText>(R.id.edtTitulo)
        val Autor = findViewById<EditText>(R.id.edtAutor)
        val btnCadastrar = findViewById<Button>(R.id.btnCadastrar)

        btnCadastrar.setOnClickListener {
            val titulo = Titulo.text.toString()
            val autor = Autor.text.toString()

            val intent = Intent(this, SegundaActivity::class.java)

            intent.putExtra("TITULO_LIVRO", titulo)
            intent.putExtra("AUTOR_LIVRO", autor)

            startActivity(intent)
        }
    }
}