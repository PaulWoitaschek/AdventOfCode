package aoc.year2026

import aoc.library.solvePart1
import aoc.library.solvePart2
import kotlin.test.assertEquals
import org.junit.jupiter.api.Test

class Day5Test {

  private val testInput: String = "[9] [*9] [/2] [1->9] [oct] [bksp]"

  @Test
  fun part1TestInput() {
    assertEquals(4268, Day5.solvePart1(testInput))
  }

  @Test
  fun octalTest() {
    with(Day5) {
      assertEquals(173, 123.applyInstruction(Day5.Instruction.Oct))
      assertEquals(255, 173.applyInstruction(Day5.Instruction.Oct))
    }
  }

  @Test
  fun part1() {
    assertEquals(21660, Day5.solvePart1())
  }

  @Test
  fun part2TestInput() {
    assertEquals(35332647, Day5.solvePart2(testInput))
  }

  @Test
  fun part2() {
    assertEquals(41762945, Day5.solvePart2())
  }
}
