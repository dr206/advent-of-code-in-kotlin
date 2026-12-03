package com.dr206.adventOfCode.year26

import com.dr206.adventOfCode.common.AocSample
import com.dr206.adventOfCode.common.aocDay

fun main() = aocDay(
    year = object {}.javaClass.`package`.name.split(".").last(),

    day = 2,

    part1 = { input ->
        val part1: (List<String>) -> List<String> = { it }

        solution(input, part1).first()
    },

    part2 = { input ->
        val part2: (List<String>) -> List<String> =  { input ->
            val distances = "roygbv".withIndex()
                .associate { (index, char) -> char to if (index == 0) 6 else index }
                .entries
                .sortedByDescending { it.value }

            input.map { line -> line.groupingBy { it }.eachCount() }
                .map { freq -> distances.joinToString(separator = "") { it.key.toString().repeat(freq[it.key] ?: 0) } }
        }

        solution(input, part2).first()
    },

    samples = listOf(
        AocSample(
            name = "test_part1_1",
            expectedPart1 = 11L
        ),
        AocSample(
            name = "test_part1_2",
            expectedPart1 = 30L
        ),
        AocSample(
            name = "test_part1_3",
            expectedPart1 = 35L
        ),

        AocSample(
            name = "test_part2_1",
            expectedPart2 = 33L
        ),
        AocSample(
            name = "test_part2_2",
            expectedPart2 = 55L
        ),
        AocSample(
            name = "test_part2_3",
            expectedPart2 = 103L
        ),
    )
)

private fun solution(input: List<String>, reshape: (List<String>) -> List<String>): List<Long> {
    return reshape(input)
        .map { "r$it" }
        .map { line -> line.map { "roygbv".indexOf(it) } }
        .map {
            it.zipWithNext { c1, c2 -> (c2 -  c1 - 1).mod(6) + 1 }
                .sum()
                .toLong()
        }
}
