package com.dr206.adventOfCode.year26

import com.dr206.adventOfCode.common.AocSample
import com.dr206.adventOfCode.common.aocDay

fun main() = aocDay(
    year = object {}.javaClass.`package`.name.split(".").last(),

    day = 4,

    part1 = { input ->
        solution(input) { it }
    },

    part2 = { input ->
        solution(input) { listOf(it.joinToString("")) }
    },

    samples = listOf(
        AocSample(
            name = "test_part1",
            expectedPart1 = 16,
        ),
        AocSample(
            name = "test_part2",
            expectedPart2 = 16,
        ),
    )
)

private fun solution(
    input: List<String>,
    transform: (List<String>) -> List<String>
): Int {
    fun shortestSequence(colors: List<Char>, q: Int): Int = if (
        colors.withIndex()
            .groupBy({ it.index % q }, { it.value })
            .values
            .map { (it.toSet() - '?').size }
            .all { it <= 1 }
        ) q else shortestSequence(colors, q+1)

    return transform(input).sumOf { shortestSequence(it.toCharArray().toList(), 1) }
}
