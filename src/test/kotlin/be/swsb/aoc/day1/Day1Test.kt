package be.swsb.aoc.day1

import be.swsb.aoc.util.Debugging
import be.swsb.aoc.util.Debugging.debug
import be.swsb.aoc.util.readFile
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

class Day1Test {
    @Test
    fun `part 1`() {
        val input = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
        """.trimIndent()

        Debugging.enable()
        solve1(input) shouldBe 186276
        solve1(readFile("day1/input.txt")) shouldBe 392977760
    }

    @Test
    fun `part 2`() {
        solve2(readFile("day1/input.txt")) shouldBe 93999312
    }
}

fun solve1(input: String): Int {
    return input.lines()
        .map { it.toInt() }
        .groupBy { it }
        .mapValues { [_, v] -> v.count() }
        .map { [k,v] -> v to k }
        .sortedByDescending(Pair<Int, Int>::first).debug { it.toString() }
        .take(3)
        .map(Pair<Int,Int>::second).debug { it.toString() }
        .reduce { acc, i -> i*acc }
}

fun solve2(input: String): Int {
    return input.lines()
        .map { it.toInt() }
        .groupBy { it }
        .mapValues { [_, v] -> v.count() }
        .map { [k,v] -> v to k }
        .sortedBy(Pair<Int, Int>::first)
        .take(3)
        .map(Pair<Int,Int>::second)
        .reduce { acc, i -> i*acc }
}
