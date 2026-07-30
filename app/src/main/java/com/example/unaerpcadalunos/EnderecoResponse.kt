package com.example.unaerpcadalunos

import com.google.gson.annotations.SerializedName

data class EnderecoResponse(
    @SerializedName("logradouro") val logradouro: String?,
    @SerializedName("bairro") val bairro: String?,
    @SerializedName("localidade") val localidade: String?, // No ViaCEP, cidade é 'localidade'
    @SerializedName("uf") val uf: String?,
    @SerializedName("erro") val erro: Boolean?
)