package co.uk.tomkuhn.aoc26

import co.uk.tomkuhn.utils.AOC

class Aoc2026 {
    companion object{
        fun getInputPath(name: String): String{
            return Aoc2026::class.java.getResource("$name").path ?: ""
        }

        fun getTestInputPath(name: String): String{
            return Aoc2026::class.java.getResource("$name-test").path ?: ""
        }
    }
}
