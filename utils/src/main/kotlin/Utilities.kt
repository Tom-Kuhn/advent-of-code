package co.uk.tomkuhn.utils

import java.util.Spliterator
import kotlin.io.path.Path
import kotlin.io.path.readText

class AOC{
    companion object {
        fun readInput(path:String): String{
           val sanitisedPath = if(path.startsWith("/")) path.drop(1) else path
           return Path(sanitisedPath).readText()
        }

        fun readInputList(path:String, spliterator: String = System.lineSeparator()): List<String> {
           return readInput(path).split(spliterator)
        }

        fun <T> readInputList(path:String, spliterator: String = System.lineSeparator(), map: (String) -> T): List<T> {
           return readInput(path).split(spliterator).map { map(it) }
        }
    }
}