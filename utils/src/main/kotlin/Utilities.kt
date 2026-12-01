package co.uk.tomkuhn.utils

import kotlin.io.path.Path
import kotlin.io.path.readText
import kotlin.time.measureTime

class AOC {
    companion object {
        fun readInput(path: String): String {
            val sanitisedPath = if (path.startsWith("/")) path.drop(1) else path
            return Path(sanitisedPath).readText()
        }

        fun readInputList(path: String, spliterator: String = System.lineSeparator()): List<String> {
            return readInput(path).split(spliterator)
        }

        fun <T> readInputList(path: String, spliterator: String = System.lineSeparator(), map: (String) -> T): List<T> {
            return readInput(path).split(spliterator).map { map(it) }
        }

        fun <T> test(year: Int, day: Int, part: Int, expected: Int, action: () -> T) {
            var result: T
            val timeTaken = measureTime {
                result = action()
            }
            if (result != expected) throw RuntimeException("TEST::::: Advent of Code $year - Day $day, Part $part: FAILED, expected $expected, got $result")
            println("Advent of Code $year - Day $day, Part $part: PASSED, took ${timeTaken.inWholeMilliseconds}ms")
        }

        fun <T> action(year: Int, day: Int, part: Int, action: () -> T) {
            var result: T
            val timeTaken = measureTime {
                result = action()
            }
            println("Advent of Code $year - Day $day, Part $part: $result${System.lineSeparator()}...took ${timeTaken.inWholeMilliseconds}ms${System.lineSeparator() + System.lineSeparator()}")
        }
    }
}