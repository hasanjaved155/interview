package com.example.interview

sealed class SealedResult
data class Success(val data: String) : SealedResult()
data class Error(val message: String) : SealedResult()
object Loading : SealedResult()

fun processResult(result: SealedResult) {
    when (result) {
        is Success -> println("Success: ${result.data}")
        is Error -> println("Error: ${result.message}")
        Loading -> println("Loading...")
    }
}

fun fetchUserProfile(fromServer: Boolean): SealedResult {
    return when {
        fromServer -> {
            Success("User: Javed, Age: 25")
        }

        else -> {
            Error("Server not reachable")
        }
    }
}

fun main() {
    processResult(Loading)
    // Example 1: Success case
    val successResult = fetchUserProfile(true)
    processResult(successResult)

    // Example 2: Error case
    val errorResult = fetchUserProfile(false)
    processResult(errorResult)
}