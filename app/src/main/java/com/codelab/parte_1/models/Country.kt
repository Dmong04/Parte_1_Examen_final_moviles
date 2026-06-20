package com.codelab.parte_1.models

import java.io.Serializable
// País
data class Country(
    val name: String,
    val flagEmoji: String,
    val capital: String,
    val language: String,
    val population: String
) : Serializable