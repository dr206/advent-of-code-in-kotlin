package com.dr206.adventOfCode.year26

import com.dr206.adventOfCode.common.AocSample
import com.dr206.adventOfCode.common.aocDay

fun main() = aocDay(
    year = object {}.javaClass.`package`.name.split(".").last(),

    day = 1,

    part1 = { input ->
        solution(input) { take(it) }
    },

    part2 = { input ->
        solution(input) { takeLast(it) }
    },

    samples = listOf(
        AocSample(
            expectedPart1 = 186276,
            expectedPart2 = 193050
        )
    )
)

private fun solution(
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
}
