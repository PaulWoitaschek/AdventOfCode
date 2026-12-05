package aoc.year2026

import aoc.library.Puzzle

object Day5 : Puzzle<Int, Int>(day = 5) {

  override fun solvePart1(input: String): Int {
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
      .map { instructions ->
        instructions.fold(0) { sum, instruction ->
          sum.applyInstruction(instruction).takeIf { it < 10000 } ?: sum
        }
      }
      .distinct()
      .sum()
  }

  fun Int.applyInstruction(instruction: Instruction): Int {
    return when (instruction) {
      is Instruction.Append -> this * 10 + instruction.value
      Instruction.Back -> if (this < 10) 0 else this / 10
      is Instruction.Div -> this / instruction.value
      is Instruction.Multiply -> this * instruction.value
      Instruction.Oct -> this.toString(8).toInt()
      is Instruction.Replace ->
        this.toString()
          .replace(instruction.current.toString(), instruction.replacement.toString())
          .toInt()
    }.takeUnless { it > 9999 } ?: this
  }

  override fun solvePart2(input: String): Int {
    val allInstructions = input.split(" ").map(Instruction::parse)
    val checked = mutableSetOf<Int>()
    fun runInstructions(number: Int) {
      if (!checked.add(number)) return
      allInstructions.forEach { instruction ->
        runInstructions(number.applyInstruction(instruction))
      }
    }
    runInstructions(0)
    return checked.sum()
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
