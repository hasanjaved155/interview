package com.example.interview

import android.os.Handler
import android.os.Looper
import java.util.concurrent.atomic.AtomicInteger

class InterviewMain {
    // without atomicity
    var count = 0
    fun raceFunIncrement() {
        count++
    }

    // with synchronization
    // ----------case - 1 with @Synchronized annotation--------------- //
    var count2 = 0

    @Synchronized
    fun increment() {
        count2++
    }

    //-----------case - 2 with atomic numbers---------------//
    val count3 = AtomicInteger(0)
}

class WorkerThread : Thread() {
    //-----------3 handler and looper---------------//
    lateinit var handler: Handler
    override fun run() {
        Looper.prepare()
        handler = Handler(Looper.myLooper()!!)
        Looper.loop()
    }
}

@Volatile
var running = true

fun main() {
    //------------------1------------------//
//    val myThread = Thread {
//        for (i in 1..5){
//            println("Thread is running $i")
//            Thread.sleep(1000)
//        }
//    }
//    myThread.start()
//    println("Main thread is running")
//
//    for (i in 1..5){
//        println("Main thread is running $i")
//        Thread.sleep(1000)
//    }

    //--------------------------2-----------------------//

//    val threads = mutableListOf<Thread>()
//
//    val interviewMain = InterviewMain()
//    for (i in 1..1000){
//        val thread = Thread {
//            interviewMain.raceFunIncrement()
//        }
//        thread.start()
//        threads.add(thread)
//    }
//
//    val threads2 = mutableListOf<Thread>()
//
//    for (i in 1..1000){
//        val thread = Thread{
//            interviewMain.increment()
//        }
//        thread.start()
//        threads2.add(thread)
//    }
//
//    threads.forEach { it.join() }
//    threads2.forEach { it.join() }
//
//    println("final count : ${interviewMain.count}")
//    println("final count2 : ${interviewMain.count2}")

//    val interviewMain = InterviewMain()
//
//    val threads = List(1000){
//        Thread{
//            interviewMain.count3.incrementAndGet()
//        }
//    }
//    threads.forEach{it.start()}
//    threads.forEach{it.join()}
//    println("count3 : ${interviewMain.count3}")

    //--------3 loopers and handler in main activity----------------//

    //--------4 volatile-------------------//

//    val thread = Thread{
//        while (running){
//
//        }
//        println("Thread stopped")
//    }
//    thread.start()
//    running = false
//    thread.join()
//    println("main finished")

}