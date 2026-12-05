package com.dr206.adventOfCode.year26

import com.dr206.adventOfCode.common.AocSample
import com.dr206.adventOfCode.common.aocDay

fun main() = aocDay(
    year = object {}.javaClass.`package`.name.split(".").last(),

    day = 5,

    part1 = { input ->
        solution(input, maxButtonPresses =  3)
    },

    part2 = { input ->
        solution(input, maxDisplay = 9999)

    },

    samples = listOf(
        AocSample(
            name = "test",
            expectedPart1 = 4268,
            expectedPart2 = 35332647,
        ),
    )
)

private fun solution(
    input: List<String>,
    maxButtonPresses: Int = Int.MAX_VALUE,
    maxDisplay: Int = Int.MAX_VALUE,
): Int {

    val operations: List<(Int) -> Int?> = input.first()
        .split(" ")
        .map { it.removePrefix("[").removeSuffix("]") }
        .map {
            when {
                it.startsWith("*") -> {
                    it.drop(1).toInt()
                        .let { factor -> { n: Int -> n * factor } }
                }

                it.startsWith("/") -> {
                    it.drop(1).toInt()
                        .let { divisor -> { n: Int -> n.floorDiv(divisor) } }
                }

                it.contains("->") -> {
                    it.split("->")
                        .let { (find, replace) -> { n: Int -> n.toString().replace(find, replace).toIntOrNull() } }
                }

                it == "oct" -> { n: Int -> n.toString(8).toIntOrNull() }
                it == "bksp" -> { n: Int -> n.toString().dropLast(1).toIntOrNull() ?: 0 }
                else -> {
                    it.toInt()
                        .let { digit -> { n: Int -> if (n == 0) digit else "$n$it".toIntOrNull() } }
                }
            }
        }

    fun findDistinctNumbers(seen: Set<Int>, unseen: Set<Int>, iteration: Int): Set<Int> {
        val allSeen = seen + unseen
        if (iteration > maxButtonPresses) return allSeen

        return unseen.asSequence()
            .flatMap { number -> operations.asSequence().mapNotNull { op -> op(number) } }
            .filter { it <= maxDisplay }
            .filter { !allSeen.contains(it) }
            .toSet()
            .let { newNumbers ->
                if (newNumbers.isEmpty())
                    allSeen
                else
                    findDistinctNumbers(allSeen, newNumbers, iteration + 1)
            }
    }

    return findDistinctNumbers(emptySet(), setOf(0), 1).sum()
}
