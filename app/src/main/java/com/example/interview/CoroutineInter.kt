package com.example.interview

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking


fun main() = runBlocking {
    //--------------for thread-------------------//
//    println("Main starts : ${Thread.currentThread().name}")
//    Thread {
//        println("Fake work starts : ${Thread.currentThread().name}")
//        Thread.sleep(8000)
//        println("Fake work finished : ${Thread.currentThread().name}")
//    }.start()
//    println("Main Continues : ${Thread.currentThread().name}")
//    Thread.sleep(10000)
//    println("Main ends : ${Thread.currentThread().name}")

    //-------------------for coroutine---------------------//

//    println("Main starts : ${Thread.currentThread().name}")
//    launch {
//        println("Fake work starts : ${Thread.currentThread().name}")
//        delay(8000)
//        println("Fake work finished : ${Thread.currentThread().name}")
//    }
//    println("Main Continues : ${Thread.currentThread().name}")
//    delay(10000)
//    println("Main ends : ${Thread.currentThread().name}")

    // eg - 2

//    println("Main starts : ${Thread.currentThread().name}")
//    val job1 = launch {
//        delay(5000)
//        println("job1 finished : ${Thread.currentThread().name}")
//    }
//
//    val job2 = launch {
//        delay(8000)
//        println("job2 finished : ${Thread.currentThread().name}")
//    }
//    println("main waiting for coroutines to finish")
//    job1.join()
//    job2.join()
//    println("main ends")

    // eg-3 async and await()
//    println("Main starts : ${Thread.currentThread().name}")
//    val job1 = async {
//        delay(5000)
//        println("job1 finished : ${Thread.currentThread().name}")
//        10
//    }
//
//    val job2 = async {
//        delay(8000)
//        println("job2 finished : ${Thread.currentThread().name}")
//        "Javed"
//    }
//    println("main waiting for coroutines to finish")
//    println(job1.await())
//    println(job2.await())
//    println("main ends")

    // eg-4 suspend function

//    println("Fetching user...")
//    val user = getUser()
//    println("User is : $user")

//    println("Fetching user...")
//    val user = async { getUser() }
//    println("User is : ${user.await()}")

    // eg-5 dispatchers
//    val scope = CoroutineScope(Dispatchers.Default)
//
//    scope.launch(Dispatchers.IO) {
//        println("IO work on ${Thread.currentThread().name}")
//    }
//    scope.launch(Dispatchers.Default) {
//        println("CPU work on ${Thread.currentThread().name}")
//    }
//
//    Thread.sleep(2000) // keep JVM alive long enough to see output

    coroutineScope {
        launch(Dispatchers.IO) {
            println("IO work on ${Thread.currentThread().name}")
        }
        launch(Dispatchers.Default) {
            println("CPU work on ${Thread.currentThread().name}")
        }

        Thread.sleep(2000) // keep JVM alive long enough to see output
    }
}

suspend fun getUser(): String {
    delay(5000)
    return "Javed"
}
