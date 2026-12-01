package aoc.year2026

import aoc.library.Puzzle

object Day1 : Puzzle<Long, Long>(day = 1) {
  override fun solvePart1(input: String): Long {
    return solve(input, largest = true)
  }

  private fun solve(input: String, largest: Boolean): Long {
    return input.lines().map { it.toLong() }
      .groupingBy { it }
      .eachCount()
      .toList()
      .sortedByDescending { (_, count) -> count }
      .let {
        if (largest) it.take(3) else it.takeLast(3)
      }
      .map { it.first }
      .reduce(Long::times)
  }

  override fun solvePart2(input: String): Long {
    return solve(input, largest = false)
  }
}
