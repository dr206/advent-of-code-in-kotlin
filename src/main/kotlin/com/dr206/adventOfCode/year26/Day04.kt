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
    fun String.shortestSequence(): Int = (1..length).first { q ->
        chunked(q).let { chunks ->
            (0 until q).all { col ->
                chunks.mapNotNull { it.getOrNull(col) }.toSet().minus('?').size <= 1
            }
        }
    }

    return transform(input).sumOf { it.shortestSequence() }
}
