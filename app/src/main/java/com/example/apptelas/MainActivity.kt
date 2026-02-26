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

        val edtTitulo = findViewById<EditText>(R.id.edtTitulo)
        val edtAutor = findViewById<EditText>(R.id.edtAutor)
        val edtAno = findViewById<EditText>(R.id.edtAno)
        val btnCadastrar = findViewById<Button>(R.id.btnCadastrar)

        btnCadastrar.setOnClickListener {
            val titulo = edtTitulo.text.toString()
            val autor = edtAutor.text.toString()
            val ano = edtAno.text.toString()

            val intent = Intent(this, SegundaActivity::class.java)

            intent.putExtra("TITULO_LIVRO", titulo)
            intent.putExtra("AUTOR_LIVRO", autor)
            intent.putExtra("ANO_LIVRO", ano)

            startActivity(intent)
        }
    }
}