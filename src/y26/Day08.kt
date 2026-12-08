package y26

import join
import puzzle
import java.math.BigInteger

/**
 * [AOC 2026 Day 8](https://adventofcode.com/2026/day/8)
 */
fun main() = puzzle(2026, 8) {
    val seed = inputLines[0].drop(6)
    val start = inputLines[1].drop(16).toInt()
    val len = inputLines[2].drop(17).toInt()

    submit {
        val total = start + len
        var cur = seed
        var n = 1

        while (cur.length < total) {
            cur += cur.substring(n-1, n-1+n).reversed()
            n += 1
        }

        cur.substring(start-1, start-1+len)
    }

    submit {
        val start = start.toLong() + 100000000000000L
        val len = len.toLong()
        val slen = seed.length

        fun reverse(i: Long): Char {
            var i = i
            while (i > slen) {
                val x = i - slen
                val n = (BigInteger.valueOf(8 * x - 7).sqrt().toLong() + 1) / 2

                val prev = (n-1) * n/2
                val k = x - prev-1
                i = (2*n - 1) - k
            }

            return seed[(i-1).toInt()]
        }

        (start..<start+len).map { reverse(it) }.join()
    }
}
