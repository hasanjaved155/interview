package com.example.interview

class HOF {
    // normal function
    fun add(a: Int, b: Int): Int {
        return a + b
    }

    // higher order function
    //1. function as return
    fun operateOnSum(): ((Int, Int) -> Int) {
//        return { a: Int, b: Int -> a + b }
//        or
        return ::add
    }

    //2. function as parameter
    fun operateOnNumbers(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
        return operation(a, b)
    }

    fun getOperation(operation: String): (Int, Int) -> Int {
        return when (operation) {
            "+" -> { a, b -> a + b }
            "-" -> { a, b -> a - b }
            "*" -> { a, b -> a * b }
            "/" -> { a, b -> a / b }
            else -> throw IllegalArgumentException("Invalid operation")
        }
    }
}

fun main() {
    val hof = HOF()
    val sum = hof.operateOnSum()
    println(sum(2, 4))
    //println(hof.operateOnNumbers(2,4){a,b -> a+b})
    // or
//    println(hof.operateOnNumbers(2,4,hof::add))
    println(hof.operateOnNumbers(2, 4) { a, b -> hof.add(a, b) })
    //3. function as para and return both

    val sum2 = hof.operateOnSum()// function return as parameter
    // function passing as parameter
    //println(hof.operateOnNumbers(2,4){a,b -> sum2(a,b)})
    println(hof.operateOnNumbers(2, 4, sum2))

    val operator = hof.getOperation("+")
    println(operator(2, 3))
}