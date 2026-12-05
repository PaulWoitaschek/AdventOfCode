package aoc.year2026

import aoc.library.Puzzle

object Day5 : Puzzle<Long, Long>(day = 5) {

  override fun solvePart1(input: String): Long {
    val allInstructions = input.split(" ").map(Instruction::parse)

    val combinations = mutableListOf<List<Instruction>>()

    fun findCombinations(current: List<Instruction>) {
      if (current.size == 3) {
        combinations.add(current)
        return
      }

      allInstructions.forEach { instruction ->
        findCombinations(current + instruction)
      }
    }

    allInstructions.forEach {
      findCombinations(listOf(it))
    }

    return combinations
      .map {
        solve(it)
      }
      .distinct()
      .sum()
  }

  fun Long.applyInstruction(instruction: Instruction): Long {
    val value = this
    return when (instruction) {
      is Instruction.Append -> {
        "${value}${instruction.value}".toLong()
      }
      Instruction.Back -> {
        if (value < 10) {
          0
        } else value.toString().dropLast(1).toLong()
      }
      is Instruction.Div -> {
        value.floorDiv(instruction.value)
      }
      is Instruction.Multiply -> {
        value * instruction.value
      }
      Instruction.Oct -> {
        value.toString(8).toLong()
      }
      is Instruction.Replace -> {
        value
          .toString()
          .replace(instruction.current.toString(), instruction.replacement.toString())
          .toLong()
      }
    }
  }

  private fun solve(instructions: List<Instruction>): Long {
    return instructions.fold(0L) { sum, instruction ->
      sum.applyInstruction(instruction)
    }
  }

  override fun solvePart2(input: String): Long {
    TODO()
  }

  sealed interface Instruction {
    value class Append(val value: Int) : Instruction

    value class Multiply(val value: Int) : Instruction

    value class Div(val value: Int) : Instruction

    value class Replace(val current: Int, val replacement: Int) : Instruction

    data object Oct : Instruction

    data object Back : Instruction

    companion object {
      fun parse(value: String): Instruction {
        val withoutBrackets = value.drop(1).dropLast(1)
        return when {
          withoutBrackets == "bksp" -> Back
          withoutBrackets == "oct" -> Oct
          withoutBrackets.first() == '*' -> Multiply(withoutBrackets.drop(1).toInt())
          withoutBrackets.first() == '/' -> Div(withoutBrackets.drop(1).toInt())
          withoutBrackets.contains("->") -> {
            val [current, replacement] = withoutBrackets.split("->").map(String::toInt)
            Replace(current = current, replacement = replacement)
          }
          else -> Append(withoutBrackets.toInt())
        }
      }
    }
  }
}
