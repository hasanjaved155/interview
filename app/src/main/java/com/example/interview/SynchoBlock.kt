package com.example.interview

class SynchoBlock {
    private var counter = 0
    private val lock = Any()
    fun increment() {
        synchronized(lock) {
            counter++
        }
    }

    fun getCounter(): Int {
        return counter
    }
}

class Message {
    var content: String? = null
    var isEmpty = true
    val lock = Object()
    fun producer() {
        synchronized(lock) {
            while (!isEmpty) {
                lock.wait()
            }
            content = "Hello from Producer"
            isEmpty = false
            println("produced : $content")
            lock.notify()
        }
    }

    fun consumer() {
        synchronized(lock) {
            while (isEmpty) {
                lock.wait()
            }
            println("consumed : $content")
            isEmpty = true
            lock.notify()
        }
    }
}

fun main() {
    // example - 1
    val synchoBlock = SynchoBlock()
    val threads = List(1000) {
        Thread {
            synchoBlock.increment()
        }
    }
    threads.forEach { it.start() }
    threads.forEach { it.join() }
    println("counter : ${synchoBlock.getCounter()}")

    // example - 2

    val message = Message()

    val producer = Thread {
        message.producer()
    }
    val consumer = Thread {
        message.consumer()
    }

    consumer.start()
    producer.start()
}