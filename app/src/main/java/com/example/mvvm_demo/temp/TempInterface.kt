package com.example.mvvm_demo.temp

interface TempInterface<in T> {
    fun handle(event: T)
}