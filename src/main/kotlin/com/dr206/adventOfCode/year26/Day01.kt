package com.dr206.adventOfCode.year26

import com.dr206.adventOfCode.readInput

fun main() {

    fun solution(
        input: List<String>,
        selector: List<String>.(Int) -> List<String>
    ): Int {
        return input.groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .map { it.key }
            .selector(3)
            .mapNotNull { it.toIntOrNull() }
            .reduce { acc, num -> acc * num }
            .also { println(it) }
    }

    fun part1(input: List<String>): Int {
        return solution(input) { take(it) }
    }

    fun part2(input: List<String>): Int {
        return solution(input) { takeLast(it) }
    }

    val testInput = readInput("year26/Day01_test")
    val input = readInput("year26/Day01")

    check(part1(testInput) == 186276)
    println("Part 1 ${part1(input).also { check(it == 164978112) }}")

    check(part2(testInput) == 193050)
    println("Part 2 ${part2(input).also { check(it == 115458408) }}")

}

