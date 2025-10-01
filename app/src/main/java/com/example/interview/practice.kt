package com.example.interview

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

fun main() = runBlocking {
    println("Start of main coroutine")

    launch(Dispatchers.IO) {
        println("Start of child coroutine")
        fetchData()
        println("End of child coroutine")
    }
    // Need result: Fetch user profile (withContext use case)
    val userProfile = withContext(Dispatchers.IO) {
        println("Fetching user profile from server... on ${Thread.currentThread().name}")
        delay(1000)
        "User: Javed, Age: 25"
    }

    println("End of main coroutine")
}

suspend fun fetchData() {
//    println("Fetching data... ")
    delay(500L)
//    println("Data fetched successfully")
}
