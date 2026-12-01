package day1

import Day

class Day1(isTest: Boolean) : Day(isTest) {

    fun part1(): Int {
        val lines = Helper2026.readAsLines(inputFile).map { it.toInt() };
        val sortedFreq = lines.groupingBy { it }.eachCount().entries.sortedByDescending { it.value };
        return sortedFreq.take(3).map{it.key}.reduce { acc, x -> acc * x  }
    }

    fun part2(): Int {
        val lines = Helper2026.readAsLines(inputFile).map { it.toInt() };
        val sortedFreq = lines.groupingBy { it }.eachCount().entries.sortedBy { it.value };
        return sortedFreq.take(3).map{it.key}.reduce { acc, x -> acc * x  }
    }
}