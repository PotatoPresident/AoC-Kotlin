package y26

import puzzle
import splitWhitespace

/**
 * [AOC 2026 Day 5](https://adventofcode.com/2026/day/5)
 */
fun main() = puzzle(2026, 5) {
    val buttons = input.splitWhitespace().map { it.drop(1).dropLast(1) }.map { s ->
        when {
            s.contains("*") -> { cur: Int -> s[1].digitToInt() * cur }
            s.contains("/") -> { cur: Int -> cur / s[1].digitToInt() }
            s.contains("->") -> { cur: Int ->
                val [a, b] = s.split("->")
                cur.toString().replace(a, b).toInt()
            }
            s.contains("oct") -> { cur: Int -> cur.toString(8).toInt() }
            s.contains("bksp") -> { cur: Int -> cur / 10 }
            else -> { cur: Int -> (cur.toString() + s[0]).toInt() }
        }
    }

    submit {
        buttons.flatMap { a ->
            buttons.flatMap { b ->
                buttons.map { c ->
                    a(b(c(0)))
                }
            }
        }.distinct().sum()
    }

    submit {
        val visited = mutableSetOf(0)
        val queue = ArrayDeque(listOf(0))

        while (queue.isNotEmpty()) {
            val cur = queue.removeFirst()
            for (b in buttons) {
                val next = b(cur)
                if (next <= 9999 && visited.add(next)) {
                    queue.add(next)
                }
            }
        }

        visited.sum()
    }
}
