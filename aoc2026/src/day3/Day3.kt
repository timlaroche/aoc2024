package day3

import Day

class Day3(isTest: Boolean) : Day(isTest) {

    fun genSquare(topLeft: Pair<Int, Int>, length: Int): List<Pair<Int, Int>> {
        val res = mutableListOf<Pair<Int, Int>>();
        // tl
        res.add(topLeft);
        // tr
        res.add(Pair(topLeft.first, topLeft.second + length));
        // bl
        res.add(Pair(topLeft.first + length, topLeft.second));
        // br
        res.add(Pair(topLeft.first + length, topLeft.second + length));
        return res;
    }

    fun part1(): Int {
        val grid = Helper2026.readAsCharGrid(inputFile);
        var count = 0;
        grid.forEachIndexed { rowIndex, row ->
            row.forEachIndexed { colIndex, char ->
                if (char == '#') {
                    for (size in grid.indices) {
                        val possibleSquare = genSquare(Pair(rowIndex, colIndex), size + 1)
                        var contains = true;
                        possibleSquare.forEach {
                            try {
                                if (grid[it.first][it.second] != '#') {
                                    contains = false
                                }
                            } catch (_: Exception) {
                                contains = false
                            }
                        }
                        if (contains) count += 1
                    }
                }
            }
        }
        return count;
    }

    data class Quad(val coords: Set<Pair<Int, Int>>) {}

    fun part2(): Int {
        val grid = Helper2026.readAsCharGrid(inputFile);
        var count = 0;
        var quads = mutableListOf<Quad>();
        val coords = ArrayList<Pair<Int, Int>>();
        grid.forEachIndexed { rowIndex, row ->
            row.forEachIndexed { colIndex, char ->
                if (char == '#') {
                    for (size in grid.indices) {
                        val possibleSquare = genSquare(Pair(rowIndex, colIndex), size + 1)
                        var contains = true;
                        possibleSquare.forEach {
                            try {
                                if (grid[it.first][it.second] != '#') {
                                    contains = false
                                }
                            } catch (_: Exception) {
                                contains = false
                            }
                        }
                        if (contains) quads.add(Quad(possibleSquare.toSet()))
                    }
                }
                coords.add(Pair(rowIndex, colIndex));
            }
        }

        for (i in coords.indices) {
            for (j in coords.indices) {
                // for each point, find another point that is '#'
                val p1 = coords.get(i)
                val p2 = coords.get(j)
                if (grid[p1.first][p1.second] == '#' && grid[p2.first][p2.second] == '#' && p1 != p2) {
                    // work out gradient
                    val dx = p2.first - p1.first
                    val dy = p2.second - p1.second

                    // is it rotated i.e is the two points a slope or a straight line; ignore the straight line
                    try {
                        val g = dy / dx
                        if (g == 0) continue
                    } catch (_: ArithmeticException) {
                        continue
                    }

                    // since it's square, you will can just to move in the same amount these points to find the other point
                    val targetP3 = Pair(p1.first + dy, p1.second - dx)
                    val targetP4 = Pair(targetP3.first + dx, targetP3.second + dy);

                    // do they exist?
                    var contains = false;
                    try {
                        val p3e = grid[targetP3.first][targetP3.second] == '#'
                        val p4e = grid[targetP4.first][targetP4.second] == '#'
                        if (p3e && p4e) {
                            contains = true
                        }
                    } catch (_: Exception) { }

                    if (contains) {
                        // make sure it's square...
                        val t1 = lengthsquared(p1, p2)
                        val t2 = lengthsquared(p1, targetP3)
                        val t3 = lengthsquared(targetP4, targetP3)
                        val t4 = lengthsquared(targetP4, p2)
                        if (t1 == t2 && t1 == t3 && t1 == t3 && t1 == t4) {
                            quads.add(Quad(setOf(p1, p2, targetP3, targetP4)))
                            count += 1
                        }
                    }
                }
            }
        }
        return quads.map { it.coords }.distinct().size;
    }

    fun lengthsquared(p1: Pair<Int, Int>, p2: Pair<Int, Int>): Double {
        return Math.pow((p2.second.toDouble() - p1.second.toDouble()), 2.0) + Math.pow((p2.first.toDouble() - p1.first.toDouble()), 2.0)
    }
}