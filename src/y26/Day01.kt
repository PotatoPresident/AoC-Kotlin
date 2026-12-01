package y26

import counts
import productOf
import puzzle

/**
 * [AOC 2026 Day 1](https://adventofcode.com/2026/day/1)
 */
fun main() = puzzle(2026, 1) {
    val ids = inputLines.map { it.toInt() }.counts().toList()

    submit {
        ids.sortedByDescending { [_, count] -> count }.take(3).productOf { [id, _] -> id }
    }

    submit {
        ids.sortedBy { [_, count] -> count }.take(3).productOf { [id, _] -> id }
    }
}
