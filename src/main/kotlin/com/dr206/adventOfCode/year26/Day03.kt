package com.dr206.adventOfCode.year26

import com.dr206.adventOfCode.common.AocSample
import com.dr206.adventOfCode.common.Vector
import com.dr206.adventOfCode.common.aocDay
import kotlin.math.abs
import kotlin.sequences.filter

fun main() = aocDay(
    year = object {}.javaClass.`package`.name.split(".").last(),

    day = 3,

    part1 = { input ->
        solution(input) { filter { (left, right) -> left.x != right.x && abs(left.x - right.x) == abs(left.y - right.y) }
            .map { (i, j) ->
                val p3 = Vector(i.x, j.y)
                val p4 = Vector(j.x, i.y)
                p3 to p4
            }
        }
    },

    part2 = { input ->
        solution(input) { filter { (left, right) -> left != right }
            .map { (i, j) ->
                val delta = Vector(j.x - i.x, j.y - i.y)

                val p3 = Vector(i.x - delta.y, i.y + delta.x)
                val p4 = Vector(j.x - delta.y, j.y + delta.x)
                p3 to p4
            }
        }
    },

    samples = listOf(
        AocSample(
            expectedPart1 = 1,
            expectedPart2 = 1,
        ),
        AocSample(
            name = "test_2",
            expectedPart1 = 1,
            expectedPart2 = 1,
        ),
        AocSample(
            name = "test_3",
            expectedPart1 = 1,
            expectedPart2 = 5,
        ),
        AocSample(
            name = "test_4",
            expectedPart1 = 2
        ),
        AocSample(
            name = "test_5",
            expectedPart1 = 30
        ),
        AocSample(
            name = "test_6",
            expectedPart2 = 196
        ),
    )
)

private fun solution(
    input: List<String>,
    transform: Sequence<Pair<Vector, Vector>>.() -> Sequence<Pair<Vector, Vector>>
): Int {
    val corners: Set<Vector> = input.withIndex().flatMap { (i, row) ->
        row.withIndex().map { (j, value) ->
            Vector(j, i) to value.toString()
        }
    }.toMap().filter { it.value == "#" }.keys

    return corners.asSequence().flatMap { i -> corners.map { i to it } }
        .transform()
        .map { (p3, p4) ->
            if (corners.contains(p3) && corners.contains(p4)) 1 else 0
        }
        .sum()/4
}
