package com.example.unaerpcadalunos

object RepositorioAlunos {
    private val listaAlunos = mutableListOf<Aluno>()

    fun adicionar(aluno: Aluno) {
        listaAlunos.add(aluno)
    }

    fun listarTodos(): List<Aluno> {
        return listaAlunos
    }
}