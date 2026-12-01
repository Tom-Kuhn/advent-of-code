package co.uk.tomkuhn.aoc26

import co.uk.tomkuhn.utils.AOC
import kotlin.time.measureTime

fun part1(input: List<Int>): Int {
    return input.groupBy { it }.values
        .sortedByDescending { it.size }
        .take(3)
        .map { it.first() }
        .reduce { acc, i -> acc * i }
}

fun part2(input: List<Int>): Int {
    return input.groupBy { it }.values
        .sortedBy { it.size }
        .take(3)
        .map { it.first() }
        .reduce { acc, i -> acc * i }
}

fun main() {
    val testInput = AOC.readInputList(Aoc2026.getInputPath("/input01-test")) { it.toInt() }
    val input = AOC.readInputList(Aoc2026.getInputPath("/input01")) { it.toInt() }

    val part1TestExpected = 186276
    var part1TestActual = 0
    val part1TestTimeTaken = measureTime {
        part1TestActual = part1(testInput)
    }
    if (part1TestActual != part1TestExpected) throw RuntimeException("Part 1  Test: FAILED, expected $part1TestExpected, got $part1TestActual")
    println("Part 1  Test: PASSED, took ${part1TestTimeTaken.inWholeMilliseconds}ms")

    var part1Result = 0
    val part1TimeTaken = measureTime {
        part1Result = part1(input)
    }
    println("PART 1: $part1Result, took ${part1TimeTaken.inWholeMilliseconds}ms")


    val part2TestExpected = 193050
    var part2TestActual = 0
    val part2TestTimeTaken = measureTime {
        part2TestActual = part2(testInput)
    }
    if (part2TestActual != part2TestExpected) throw RuntimeException("Part 2  Test: FAILED, expected $part2TestExpected, got $part2TestActual")
    println("Part 2 Test: PASSED, took ${part2TestTimeTaken.inWholeMilliseconds}ms")


    var part2Result = 0
    val part2TimeTaken = measureTime {
        part2Result = part2(input)
    }
    println("PART 2: $part2Result, took ${part2TimeTaken.inWholeMilliseconds}ms")
}