package co.uk.tomkuhn.aoc26

import co.uk.tomkuhn.utils.AOC
import kotlin.text.asSequence

object Day02 {
    fun <T> Sequence<T>.repeat() = sequence { while (true) yieldAll(this@repeat) }

    private fun action(instructions: Iterator<Char>): Int {
        var steps = 0
        var target = instructions.next()
        setOf('r', 'o', 'y', 'g', 'b', 'v').asSequence().repeat().drop(1).forEach { c ->
            steps++
            when (instructions.hasNext()) {
                true -> if (c == target) target = instructions.next()
                false -> if (c == target) return steps
            }
        }
        return 0
    }

    fun part1(input: String): Int {
        val instructions = input.asSequence().iterator()
        return action(instructions)
    }

    fun part2(input: String): Int {
        val stops = setOf('o', 'y', 'g', 'b', 'v', 'r').mapIndexed { index, s -> s to index }
        val instructions = input.toList()
            .sortedByDescending { i -> stops.first { it.first == i }.second }
            .asSequence().iterator()
        return action(instructions)
    }
}

fun main() {
    val input = AOC.readInput(Aoc2026.getInputPath("/input02"))

    AOC.test(2026, 2, 1, 16) { Day02.part1("obbvb") }
    AOC.test(2026, 2, 1, 11) { Day02.part1("roygbv") }
    AOC.test(2026, 2, 1, 30) { Day02.part1("vbgyor") }
    AOC.test(2026, 2, 1, 35) { Day02.part1("vvvvvv") }
    AOC.action(2026, 2, 1) { Day02.part1(input) }

    AOC.test(2026, 2, 2, 32) { Day02.part2("rybryb") }
    AOC.test(2026, 2, 2, 33) { Day02.part2("vrvbvg") }
    AOC.test(2026, 2, 2, 55) { Day02.part2("groovyyoyo") }
    AOC.test(2026, 2, 2, 103) { Day02.part2("roygbvroygbvroygbv") }
    AOC.action(2026, 2, 2) { Day02.part2(input) }
}