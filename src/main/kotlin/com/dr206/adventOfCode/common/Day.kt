package com.dr206.adventOfCode.common

import com.dr206.adventOfCode.readInput

data class AocSample(
    val name: String = "test",
    val expectedPart1: Any? = null,
    val expectedPart2: Any? = null
)

data class TimedResult(
    val answer: Any,
    val durationNanos: Long
)

fun aocDay(
    year: String,
    day: Int,
    part1: (List<String>) -> Any,
    part2: (List<String>) -> Any,
    samples: List<AocSample> = listOf(AocSample()),
    runReal: Boolean = true
) {
    val dayName = "${year}/Day%02d".format(day)

    println("\n========== $dayName ==========")

    val realInput = if (runReal) readInput(dayName) else null

    // Part 1
    runPart(
        part = 1,
        samples = samples,
        expected = { it.expectedPart1 },
        solution = part1,
        dayName = dayName
    )

    realInput?.let {
        printResult("Part 1", timed { part1(it) })
    }

    // Part 2
    runPart(
        part = 2,
        samples = samples,
        expected = { it.expectedPart2 },
        solution = part2,
        dayName = dayName
    )

    realInput?.let {
        printResult("Part 2", timed { part2(it) })
    }

    println("\n============================\n")
}

private fun runPart(
    part: Int,
    samples: List<AocSample>,
    expected: (AocSample) -> Any?,
    solution: (List<String>) -> Any,
    dayName: String
) {
    println("\n--- Part $part: Samples ---")

    samples.forEach { sample ->
        val expectedAnswer = expected(sample) ?: return@forEach
        val input = readInput("${dayName}_${sample.name}")

        val result = timed { solution(input) }

        check(result.answer == expectedAnswer) {
            "Part $part (${sample.name}) failed: " +
                    "expected $expectedAnswer, got ${result.answer}"
        }

        printResult(
            "Part $part [${sample.name}]",
            result,
            "PASS"
        )
    }
}

private inline fun timed(
    block: () -> Any
): TimedResult {
    lateinit var answer: Any

    val elapsed = kotlin.system.measureNanoTime {
        answer = block()
    }

    return TimedResult(answer, elapsed)
}

private fun printResult(
    label: String,
    result: TimedResult,
    status: String = ""
) {
    val timeMs = result.durationNanos / 1_000_000.0

    println(
        "%-20s %s  (%.3f ms) %s".format(
            label,
            result.answer,
            timeMs,
            status
        )
    )
}