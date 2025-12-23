package com.example.interview

// Custom LRU Cache class using LinkedHashMap
class LRUCache<K, V>(private val capacity: Int) : LinkedHashMap<K, V>(capacity, 0.75f, true) {
    override fun removeEldestEntry(eldest: MutableMap.MutableEntry<K, V>?): Boolean {
        return size > capacity
    }
}


fun main() {
    val cache = LRUCache<Int, String>(3)
    cache[1] = "one"
    cache[2] = "two"
    cache[3] = "three"
    println(cache)
    cache[1]
    println(cache)
    cache[4] = "four"
    println(cache)
}
