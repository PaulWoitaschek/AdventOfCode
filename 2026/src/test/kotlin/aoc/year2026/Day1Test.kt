package aoc.year2026

import aoc.library.solvePart1
import aoc.library.solvePart2
import kotlin.test.assertEquals
import org.junit.jupiter.api.Test

class Day1Test {
  private val testInput: String =
    """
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
    """
      .trimIndent()

  @Test
  fun part1TestInput() {
    assertEquals(186276, Day1.solvePart1(testInput))
  }

  @Test
  fun part1() {
    assertEquals(206750750, Day1.solvePart1())
  }

  @Test
  fun part2TestInput() {
    assertEquals(193050, Day1.solvePart2(testInput))
  }

  @Test
  fun part2() {
    assertEquals(25145320, Day1.solvePart2())
  }
}
