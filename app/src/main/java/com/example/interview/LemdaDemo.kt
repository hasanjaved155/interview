package com.example.interview

class LemdaDemo {
    // normal function
    fun add(a: Int, b: Int): Int {
        return a + b
    }

    fun operateOnNumbers(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
        return operation(a, b)
    }

    // lambda function
//    val add2 = {a: Int, b: Int -> a+b}
    // passing lemda to a function
    val add2: (Int, Int) -> Int = { a, b -> a + b }
}

fun main() {
    val lemda = LemdaDemo()
    println(lemda.add(2, 4))
    println(lemda.add2(2, 4))
    val sum = lemda.operateOnNumbers(5, 3) { a, b -> a + b }
    println(sum)
}
