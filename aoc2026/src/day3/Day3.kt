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

    fun genDiagonal(topLeft: Pair<Int, Int>, length: Int): List<Pair<Int, Int>> {
        val res = mutableListOf<Pair<Int, Int>>();
        res.add(topLeft);
        res.add(Pair(topLeft.first + length, topLeft.second + length));
        return res;
    }

    fun genTranslations(coords: List<Pair<Int, Int>>, value: Int): List<Pair<Int, Int>> {
        val res = mutableListOf<Pair<Int, Int>>();
        val nextFirst = Pair(coords.first().first, coords.first().second);
//        val nextSecond = = Pair(coords.second().first, coords.second().second);
        return res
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
                                if (grid[it.first][it.second] != '#') {contains = false}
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

    fun part2(): Int {
        return 0;
    }
}