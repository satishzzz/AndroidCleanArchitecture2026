package com.example.mvvm_demo.data.remote.search

data class SearchResponse(val currency: List<Currency> )

data class Currency(
    val id: String,
    val name: String,
    val type: String
)