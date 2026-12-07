package y26

import Point
import puzzle

/**
 * [AOC 2026 Day 6](https://adventofcode.com/2026/day/6)
 */
fun main() = puzzle(2026, 6) {
   val adj = mutableMapOf<Int, MutableList<Int>>()
    inputLines.forEach { line ->
        [val src, val dsts] = line.split("-")
            .let { it[0].toInt() to it[1].split(",").map { it.toInt() } }
        dsts.forEach { dst ->
            adj.putIfAbsent(src, mutableListOf())
            adj.putIfAbsent(dst, mutableListOf())
            adj[src]!!.add(dst)
            adj[dst]!!.add(src)
        }
    }

    fun bfs(node: Int): Map<Int, Int> {
        val dist = mutableMapOf(node to 0)
        val queue = ArrayDeque(listOf(node))

        while (queue.isNotEmpty()) {
            val cur = queue.removeFirst()
            for (nei in adj[cur]!!) {
                if (nei !in dist) {
                    dist[nei] = dist[cur]!! + 1
                    queue.add(nei)
                }
            }
        }

        return dist
    }

    submit {
        val corners = adj.filterValues { it.size == 2 }

        corners.keys.map { bfs(it).toList().toSet() }.reduce { a, b -> a.intersect(b) }.single().first
    }

    submit {
        val lights = mapOf(
            1 to Point(47, 30),
            2 to Point(29, 59),
            3 to Point(56, 35)
        )

        val corners = adj.filterValues { it.size == 2 }.keys.toList()
        val c0 = corners.first()
        val dist0 = bfs(c0)

        val side = corners.drop(1).minOf { dist0[it]!! }
        val c1 = corners.drop(1).first { dist0[it] == side }
        val dist1 = bfs(c1)

        fun worldPos(node: Int): Point {
            val a = dist0[node]!!
            val b = dist1[node]!!
            return Point((a-b+side) / 2, (a + b - side) / 2)
        }

        val transforms: List<(Point) -> Point> = listOf(
            { Point(it.x, it.y) },
            { Point(it.x, -it.y) },
            { Point(-it.x, it.y) },
            { Point(-it.x, -it.y) },
            { Point(it.y, it.x) },
            { Point(it.y, -it.x) },
            { Point(-it.y, it.x) },
            { Point(-it.y, -it.x) }
        )

        val p1 = worldPos(1)
        val t1 = lights[1]!!

        transforms.firstNotNullOf { transform ->
            val shifted = transform(p1)
            val offX = t1.x - shifted.x
            val offY = t1.y - shifted.y

            val fits = lights.all { [id, target] ->
                val p = transform(worldPos(id))
                p.x + offX == target.x && p.y + offY == target.y
            }

            if (fits) {
                val p2026 = transform(worldPos(2026))
                Point(p2026.x + offX, p2026.y + offY)
            } else null
        }
    }
}
