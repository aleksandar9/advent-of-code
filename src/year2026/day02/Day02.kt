package year2026.day02

import println
import readInput

fun main() {

    val pattern = "roygbv"

    fun move(from: Char, to: Char): Int {
        val fromIndex = pattern.indexOf(from)
        val toIndex = pattern.indexOf(to)
        return if (fromIndex > toIndex) {
            toIndex - fromIndex + pattern.length
        } else if (fromIndex < toIndex) {
            toIndex - fromIndex
        } else {
            pattern.length
        }
    }

    fun part1(input: List<String>): Int {
        var sum = 0
        var current = 'r'

        input[0].forEach {
            sum += move(current, it)
            current = it
        }

        return sum
    }

    fun part2(input: List<String>): Int {
        val r = input[0].count { it == 'r' }
        val v = input[0].count { it == 'v' }
        val b = input[0].count { it == 'b' }
        val g = input[0].count { it == 'g' }
        val y = input[0].count { it == 'y' }
        val o = input[0].count { it == 'o' }

        val newString = "r".repeat(r) +
                "v".repeat(v) +
                "b".repeat(b) +
                "g".repeat(g) +
                "y".repeat(y) +
                "o".repeat(o)

        return part1(listOf(newString))
    }

    // test if implementation meets criteria from the description, like:
    val testInput = readInput(pkg = "year2026/day02", name = "Day02_part1_test")
    val testInput1 = readInput(pkg = "year2026/day02", name = "Day02_part1_test_1")
    val testInput2 = readInput(pkg = "year2026/day02", name = "Day02_part1_test_2")
    val testInput3 = readInput(pkg = "year2026/day02", name = "Day02_part1_test_3")
    check(part1(testInput) == 16)
    check(part1(testInput1) == 11)
    check(part1(testInput2) == 30)
    check(part1(testInput3) == 35)
    val testInputPart2 = readInput(pkg = "year2026/day02", name = "Day02_part2_test")
    val testInputPart21 = readInput(pkg = "year2026/day02", name = "Day02_part2_test_1")
    val testInputPart22 = readInput(pkg = "year2026/day02", name = "Day02_part2_test_2")
    val testInputPart23 = readInput(pkg = "year2026/day02", name = "Day02_part2_test_3")
    check(part2(testInputPart2) == 32)
    check(part2(testInputPart21) == 33)
    check(part2(testInputPart22) == 55)
    check(part2(testInputPart23) == 103)

    val input = readInput(pkg = "year2026/day02", name = "Day02")
    part1(input).println()
    part2(input).println()
}
