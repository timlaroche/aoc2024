import day1.Day1

fun main() {
    val day = Day1(false)
    val day_test = Day1(true)
    println("======test_input======")
    println(day_test.part1())
    println(day_test.part2())
    println("======real_input======")
    println(day.part1())
    println(day.part2())
}