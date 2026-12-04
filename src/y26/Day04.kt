package y26

import join
import puzzle

/**
 * [AOC 2026 Day 4](https://adventofcode.com/2026/day/4)
 */
fun main() = puzzle(2026, 4) {
    val barcodes = inputLines

    submit {
        barcodes.sumOf { barcode ->
            (1..barcode.length).first { len ->
                (0 until len).all { i ->
                    (i until barcode.length step len)
                        .map { barcode[it] }
                        .filterNot { it == '?' }
                        .distinct().size <= 1
                }
            }
        }
    }

    submit {
        val barcode = inputLines.join()

        (1..barcode.length).first { len ->
            (0 until len).all { i ->
                (i until barcode.length step len)
                    .map { barcode[it] }
                    .filterNot { it == '?' }
                    .distinct().size <= 1
            }
        }
    }
}
