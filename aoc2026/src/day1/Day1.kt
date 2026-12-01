package day1

import Day

class Day1(isTest: Boolean) : Day(isTest) {

    fun part1(): Int {
        return Helper2026.readAsLines(inputFile)
            .map { it.toInt() }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .take(3)
            .map{it.key}
            .fold(1) { acc, x -> acc * x  }
    }

    fun part2(): Int {
        return Helper2026.readAsLines(inputFile)
            .map { it.toInt() }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedBy { it.value }
            .take(3)
            .map{it.key}
            .fold(1) { acc, x -> acc * x  }
    }
}