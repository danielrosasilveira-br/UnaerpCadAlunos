package com.example.unaerpcadalunos

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CadastroActivity : AppCompatActivity() {

    private lateinit var editNome: EditText
    private lateinit var editCep: EditText
    private lateinit var editLogradouro: EditText
    private lateinit var editBairro: EditText
    private lateinit var editCidade: EditText
    private lateinit var editEstado: EditText
    private lateinit var editNumero: EditText
    private lateinit var editComplemento: EditText
    private lateinit var btnSalvar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro)

        editNome = findViewById(R.id.editNome)
        editCep = findViewById(R.id.editCep)
        editLogradouro = findViewById(R.id.editLogradouro)
        editBairro = findViewById(R.id.editBairro)
        editCidade = findViewById(R.id.editCidade)
        editEstado = findViewById(R.id.editEstado)
        editNumero = findViewById(R.id.editNumero)
        editComplemento = findViewById(R.id.editComplemento)
        btnSalvar = findViewById(R.id.btnSalvar)

        // Monitorar quando o usuário terminar de digitar o CEP (perder o foco)
        editCep.setOnFocusChangeListener { _, hasFocus ->
            val cep = editCep.text.toString().trim()
            if (!hasFocus && cep.length == 8) {
                consultarCep(cep)
            }
        }

        btnSalvar.setOnClickListener {
            salvarAluno()
        }
    }

    private fun consultarCep(cep: String) {
        val activityContext = this // Armazena a referência limpa da Activity

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val resposta = RetrofitClient.api.buscarCep(cep)
                withContext(Dispatchers.Main) {
                    if (resposta.erro == true) {
                        Toast.makeText(activityContext, "CEP não encontrado!", Toast.LENGTH_SHORT).show()
                    } else {
                        editLogradouro.setText(resposta.logradouro ?: "")
                        editBairro.setText(resposta.bairro ?: "")
                        editCidade.setText(resposta.localidade ?: "")
                        editEstado.setText(resposta.uf ?: "")
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(activityContext, "Erro ao buscar CEP: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun salvarAluno() {
        val nome = editNome.text.toString().trim()
        val cep = editCep.text.toString().trim()
        val logradouro = editLogradouro.text.toString().trim()
        val bairro = editBairro.text.toString().trim()
        val cidade = editCidade.text.toString().trim()
        val estado = editEstado.text.toString().trim()
        val numero = editNumero.text.toString().trim()
        val complemento = editComplemento.text.toString().trim()

        if (nome.isEmpty() || cep.isEmpty() || logradouro.isEmpty()) {
            Toast.makeText(this, "Preencha o nome e um CEP válido!", Toast.LENGTH_SHORT).show()
            return
        }

        val novoAluno = Aluno(
            nome = nome,
            cep = cep,
            logradouro = logradouro,
            bairro = bairro,
            cidade = cidade,
            estado = estado,
            numero = numero,
            complemento = complemento
        )

        RepositorioAlunos.adicionar(novoAluno)
        Toast.makeText(this, "Aluno salvo com sucesso!", Toast.LENGTH_SHORT).show()
        finish()
    }
}