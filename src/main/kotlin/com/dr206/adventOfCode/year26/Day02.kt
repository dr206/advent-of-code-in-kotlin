package com.dr206.adventOfCode.year26

import com.dr206.adventOfCode.readInput

fun main() {

    fun solution(input: List<String>, reshape: (List<String>) -> List<String>): List<Long> {
        return reshape(input)
            .also { println(it) }
            .map { "r$it" }
            .map { line -> line.map { "roygbv".indexOf(it) } }
            .map {
                it.zipWithNext { c1, c2 -> (c2 -  c1 - 1).mod(6) + 1 }
                .sum()
                .toLong()
            }
    }

    fun part1(input: List<String>): List<Long> {
        val part1: (List<String>) -> List<String> = { it }

        return solution(input, part1)
    }

    fun part2(input: List<String>): List<Long> {
        val part2: (List<String>) -> List<String> =  { input ->
            val distances = "roygbv".withIndex()
                .associate { (index, char) -> char to if (index == 0) 6 else index }
                .entries
                .sortedByDescending { it.value }

            input.map { line -> line.groupingBy { it }.eachCount() }
                .map { freq -> distances.joinToString(separator = "") { it.key.toString().repeat(freq[it.key] ?: 0) } }
        }

        return solution(input, part2)
    }

    val testInput1 = readInput("year26/Day02_test_part1")
    val testInput2 = readInput("year26/Day02_test_part2")
    val input = readInput("year26/Day02")

    check(part1(testInput1) == listOf(11L, 30L, 35L))
    println("Part 1 ${part1(input).also { check(it == listOf(3930L)) }}")

    check(part2(testInput2) == listOf(33L, 55L, 103L))
    println("Part 2 ${part2(input).also { check(it == listOf(6433L)) }}")
}