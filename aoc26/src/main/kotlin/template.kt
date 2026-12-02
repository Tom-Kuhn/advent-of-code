package co.uk.tomkuhn.aoc26

import co.uk.tomkuhn.utils.AOC

object DayXX {
    fun part1(input: String): Int {
        return 0
    }

    fun part2(input: String): Int {
        return 0
    }
}

fun main() {
    val testInput = AOC.readInput(Aoc2026.getInputPath("/inputXX-test"))
    val input = AOC.readInput(Aoc2026.getInputPath("/inputXX"))

    AOC.test(2026, 0, 1, 16) { DayXX.part1(testInput) }
    AOC.action(2026, 0, 1) { DayXX.part1(input) }

    AOC.test(2026, 0, 2, 32) { DayXX.part2(testInput) }
    AOC.action(2026, 0, 2) { DayXX.part2(input) }
}