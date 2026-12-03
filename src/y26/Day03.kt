package y26

import Point
import puzzle
import toCharGrid

/**
 * [AOC 2026 Day 3](https://adventofcode.com/2026/day/3)
 */
fun main() = puzzle(2026, 3) {
    val grid = inputLines.toCharGrid()
    val points = grid.toPointMap().filterValues { it == '#' }.keys
    val maxSize = maxOf(points.maxOf { it.x }, points.maxOf { it.y })

    submit {
        points.sumOf { (val x, val y) ->
            (1..maxSize).count { len ->
                Point(x+len, y) in points &&
                Point(x, y+len) in points &&
                Point(x+len, y + len) in points
            }
        }
    }

    submit {
        points.sumOf { (val x, val y) ->
            (1..maxSize).sumOf { dx ->
                (0..maxSize).count { dy ->
                    Point(x+dx, y+dy) in points &&
                    Point(x-dy, y+dx) in points &&
                    Point(x+dx-dy, y+dy+dx) in points
                }
            }
        }
    }
}
