package co.uk.tomkuhn.aoc26

import co.uk.tomkuhn.utils.AOC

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

    AOC.test(2026, 1, 1, 186276) { part1(testInput) }
    AOC.action(2026, 1, 1) { part1(input) }

    AOC.test(2026, 1, 2, 193050) { part2(testInput) }
    AOC.action(2026, 1, 2) { part2(input) }
}