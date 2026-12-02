package year2026.day01

import println
import readInput

fun main() {

    fun part1(input: List<String>): Int {
        var sum = 1

        val counts = input.groupingBy { it }.eachCount().toList().sortedByDescending { it.second }.take(3)

        counts.forEach {
            sum *= it.first.toInt()
        }

        return sum
    }

    fun part2(input: List<String>): Int {
        var sum = 1

        val counts = input.groupingBy { it }.eachCount().toList().sortedBy { it.second }.take(3)

        counts.forEach {
            sum *= it.first.toInt()
        }

        return sum
    }

    // test if implementation meets criteria from the description, like:
    val testInput = readInput(pkg = "year2026/day01", name = "Day01_test")
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    val input = readInput(pkg = "year2026/day01", name = "Day01")
    part1(input).println()
    part2(input).println()
}
