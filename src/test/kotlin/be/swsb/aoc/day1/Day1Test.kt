package be.swsb.aoc.day1

import be.swsb.aoc.util.readFile
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

class Day1Test {
    @Test
    fun `part 1`() {
        val input = """
        """.trimIndent()

        solve1(input) shouldBe 0
        solve1(readFile("day1/input.txt")) shouldBe 0
    }
}

fun solve1(input: String): Int {
    TODO()
}
