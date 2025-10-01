package com.example.interview

@Suppress("UNREACHABLE_CODE")
class InlineDemo {
    inline fun timeInMilli(loop: () -> Unit) {
        val start = System.currentTimeMillis()
        loop()
        val end = System.currentTimeMillis()
        println("Time taken : ${end - start}")
    }

    inline fun timeInMilli2(
        noinline loop2: () -> Unit
    ): () -> Unit {
        return loop2
    }
}

fun main() {
    val inline = InlineDemo()
    inline.timeInMilli({
        for (i in 1..1000000000) {
            //println(i)
        }
    })
    val loop2 = inline.timeInMilli2({
        for (i in 1..5) {
            println(i)
        }
    })
    loop2()
}