package co.uk.tomkuhn.aoc26

import co.uk.tomkuhn.utils.AOC
import co.uk.tomkuhn.utils.Grid
import kotlin.collections.flatten
import kotlin.math.abs

object Day03 {
    fun part1(input: Grid<Char>): Int {
        val coordinates = input.findCoordinates('#')
        val candidates = coordinates.map { row ->
            row.mapIndexedNotNull { x, t ->
                val candidates = row.takeLast(row.size - x - 1)
                if (candidates.any()) candidates.map { t to it } else null
            }.flatten()
        }

        return candidates.sumOf { row ->
            row.sumOf { (o1, o2) ->
                val (x1, y1) = o1
                val (x2, y2) = o2
                val size = x2 - x1
                if (input.tryGet(x1, y1 + size) == '#' && input.tryGet(x2, y2 + size) == '#') 1 else 0
            }
        }
    }

    fun isSquare(grid: Grid<Char>, topLeft: Pair<Int, Int>, topRight: Pair<Int, Int>): Pair<Square?,Boolean> {
        val (x1, y1) = topLeft
        val (x2, y2) = topRight

        if (x1 > x2) return Pair(null, false)
        if (y1 > y2) return Pair(null, false)

        val bottomLeft = Pair(x1 - (y2 - y1), y1 + (x2 - x1))
        val bottomRight = Pair(bottomLeft.first + abs(x2 - x1), bottomLeft.second + abs(y2 - y1))
        val isSquare = (grid.tryGet(bottomLeft.first, bottomLeft.second) == '#'
                && grid.tryGet(bottomRight.first, bottomRight.second) == '#')

        return Pair(Square(topLeft, topRight, bottomLeft, bottomRight), isSquare)
    }

    data class Square(val tl:Pair<Int, Int>, val tr:Pair<Int, Int>, val br:Pair<Int, Int>, val bl:Pair<Int, Int>){
        val points = listOf(tl, tr, br, bl)

        fun isCongruent(other: Square): Boolean {
            return other.points.containsAll(points)
        }
    }

    fun part2(input: Grid<Char>): Int {
        val coordinates = input.findCoordinates('#').flatten()
        val sqTops = mutableSetOf<Square>()

        fun addSquare(square: Square) {
            if(sqTops.none{sq -> sq.isCongruent(square)}) sqTops.add(square)
        }
        coordinates.mapIndexed { index, tree ->
            coordinates.slice(index until coordinates.lastIndex)
                .drop(1)
                .map {
                    val sq = isSquare(input, tree, it)
                    if (sq.second) addSquare(sq.first!!)
                    sq
                }
        }
        return sqTops.count()
    }
}

fun main() {
    val input = Grid.parse(AOC.readInput(Aoc2026.getInputPath("/input03"))) { it }

    val testsPart1 = listOf(
        """##..#
.....
.....
.....
#...#""" to 1,
        """.#..#
.....
.....
.#..#
.....""" to 1,
        """.....
.....
.##..
.##..
.....""" to 1,
        """#.###
.##.#
##.##
.#.#.
.##.#""" to 1,
        """#..#
.##.
.##.
#..#""" to 2,
        """#...#
.....
..#.#
.....
#.#.#""" to 2,
        """#...#..
.......
..#...#
.......
#...#..
.......
..#...#""" to 2,
        """.##..
.##.#
.....
#.##.
..##.""" to 2,
        """#.#.#
.....
#.#.#
.....
#.#.#""" to 5,
        """#####
#####
#####
#####
#####""" to 30
    )

    testsPart1.forEach { (testInput, expected) ->
        println(testInput)
        println()
        val testGrid = Grid.parse(testInput) { it }
        AOC.test(2026, 3, 1, expected) { Day03.part1(testGrid) }
    }

    AOC.action(2026, 3, 1) { Day03.part1(input) }

    val testsPart2 = listOf(
    """#...#
.....
.....
.....
#...#""" to 1,

    """.#...
....#
.....
#....
...#.""" to 1,

    """..#..
.....
#...#
.....
..#...""" to 1,

    """....#..
.......
#......
.......
......#
.......
..#....""" to 1,

        """#..#..#
.......
.......
#..#..#
.......
.......
#..#..#""" to 6,

        """..#....
....#..
.#....#
...#...
#....#.
..#....
....#..""" to 6,

        """#.###
.##.#
##.##
.#.#.
.##.#""" to 5,

        """#######
#######
#######
#######
#######
#######
#######""" to 196
    )

    testsPart2.forEach { (testInput, expected) ->
        println(testInput)
        println()
        val testGrid = Grid.parse(testInput) { it }
        AOC.test(2026, 3, 2, expected) { Day03.part2(testGrid) }
    }

    AOC.action(2026, 3, 2) { Day03.part2(input) }
}