package co.uk.tomkuhn.utils

data class Grid<T>(val input: MutableList<MutableList<T>>) {
    val rows = input
    val columns = input[0].indices.map { col -> input.indices.map { row -> input[row][col] } }
    val rowIndicies = input[0].indices
    val columnIndicies = input.indices
    val width = input[0].size
    val height = input.size

    fun get(x: Int, y: Int): T {
        return input[y][x]
    }

    fun tryGet(x: Int, y: Int): T? {
        return if (x in rowIndicies && y in columnIndicies) get(x, y) else null
    }

    fun findCoordinates(target: T): List<List<Pair<Int, Int>>> {
        return columnIndicies.map { col ->
            rowIndicies.mapNotNull { row ->
                if (get(row, col) == target) Pair(row, col)
                else null
            }
        }
    }

    companion object {
        fun <N> parse(data: List<String>, map: (Char) -> N): Grid<N> {
            return Grid(data.map { row -> row.map { value -> map(value) }.toMutableList() }.toMutableList())
        }

        fun <N> parse(data: String, map: (Char) -> N): Grid<N> {
            return Grid(data.lines().map { row -> row.map { value -> map(value) }.toMutableList() }.toMutableList())
        }
    }
}