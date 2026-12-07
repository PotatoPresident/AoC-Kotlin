package y26

import Point
import com.microsoft.z3.IntExpr
import com.microsoft.z3.Native.mkSolver
import com.microsoft.z3.Status
import com.sschr15.chekt.Memoize
import counts
import findInts
import productOf
import puzzle
import splitWhitespace
import z3Context

/**
 * [AOC 2026 Day 7](https://adventofcode.com/2026/day/7)
 */
fun main() = puzzle(2026, 7) {
    val inst = inputLines.associate { line ->
        val parts = line.splitWhitespace()
        val name = parts[0]
        val rule  = when(parts[2]) {
            "at" -> Rule.At(Point(parts[3].findInts()))
            "between" -> Rule.Between(parts[3], parts[5])
            else -> Rule.From(parts[4], Point(parts[2].findInts()))
        }
        name to rule
    }

    @Memoize
    fun solve(name: String): Point {
        return when (val r = inst[name]!!) {
            is Rule.At -> r.pos
            is Rule.From -> {
                val p = solve(r.ref)
                Point(p.x + r.delta.x, p.y + r.delta.y)
            }
            is Rule.Between -> {
                val a = solve(r.a)
                val b = solve(r.b)
                Point((a.x + b.x) / 2, (a.y + b.y) / 2)
            }
        }
    }

    submit {
        solve("SHOVEL")
    }

    submit {
        z3Context {
            val solver = mkSolver()
            val xs = mutableMapOf<String, IntExpr>()
            val ys = mutableMapOf<String, IntExpr>()

            fun x(name: String) = xs.getOrPut(name) { mkIntConst("${name}_x")}
            fun y(name: String) = ys.getOrPut(name) { mkIntConst("${name}_y")}

            val two = mkInt(2)

            inputLines.forEach { line ->
                val parts = line.splitWhitespace()
                val name = parts[0]
                when(parts[2]) {
                    "at" -> {
                        val [px, py] = parts[3].findInts()
                        solver += x(name) eq mkInt(px)
                        solver += y(name) eq mkInt(py)
                    }
                    "between" -> {
                        val a = parts[3]
                        val b = parts[5]
                        solver += two * x(name) eq x(a) + x(b)
                        solver += two * y(name) eq y(a) + y(b)
                    }
                    else -> {
                        val ref = parts[4]
                        val [dx, dy] = parts[2].findInts()
                        solver += x(name) eq x(ref) + mkInt(dx)
                        solver += y(name) eq y(ref) + mkInt(dy)
                    }
                }
            }

            check(solver.check() == Status.SATISFIABLE)
            val model = solver.model
            val ansX = model.eval(x("X"), true).asLong()
            val ansY = model.eval(y("X"), true).asLong()

            Point(ansX.toInt(), ansY.toInt())
        }
    }
}

private sealed interface Rule  {
    data class At(val pos: Point) : Rule
    data class From(val ref: String, val delta: Point): Rule
    data class Between(val a: String, val b: String) : Rule
}
