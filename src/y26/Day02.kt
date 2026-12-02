package y26

import puzzle

/**
 * [AOC 2026 Day 2](https://adventofcode.com/2026/day/2)
 */
fun main() = puzzle(2026, 2) {
    val colors = "roygbv"
    val inst = input

    submit {
        var cur = 'r'

        inst.sumOf { next ->
            val dist = (colors.indexOf(next) - colors.indexOf(cur) - 1).mod(6) + 1
            cur = next
            dist
        }
    }

    submit {
        inst.length * 6 - 5
    }
}
