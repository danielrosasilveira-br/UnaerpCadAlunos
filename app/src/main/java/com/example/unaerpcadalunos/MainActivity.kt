package com.example.unaerpcadalunos

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var listViewAlunos: ListView
    private lateinit var btnIrParaCadastro: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        listViewAlunos = findViewById(R.id.listViewAlunos)
        btnIrParaCadastro = findViewById(R.id.btnIrParaCadastro)

        btnIrParaCadastro.setOnClickListener {
            val intent = Intent(this, CadastroActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        atualizarLista()
    }

    private fun atualizarLista() {
        val alunos = RepositorioAlunos.listarTodos()
        // Formatando o texto que vai aparecer na lista
        val itensLista = alunos.map { "${it.nome} - ${it.cidade}/${it.estado} (CEP: ${it.cep})" }

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, itensLista)
        listViewAlunos.adapter = adapter
    }
}