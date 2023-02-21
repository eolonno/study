fun task5() {
    printTaskIntro(5)

    // Task 5a
    printSubtaskIntro("5a")

    val array = intArrayOf(1, 12, 2, 4, 5, 9, 12)
    println("Array: $array")
    println("Array has negative numbers: ${array.any{ it < 0 }}")
    println("The last element in range 5..10: ${array.last { it in 5..10 }}")

    // Task 5b
    var numbers = listOf (10, 20, 30, 1, 2, 3, 4, 5, 5, 1, 2);
    numbers += 999

    //Оставьте только уникальные элементы.
    var set: Set<Int> = LinkedHashSet(numbers);

    //Отфильтруйте и оставьте только нечетные.
    var only_even_numbers = numbers.filter { it % 2 != 0 }

    print("Set: ")
    set.forEach{print("$it ")}
    println()

    //Примените к списку find, groupBy, all, any
    numbers.find { it == 2 }
    numbers.groupBy { it }
    numbers.all { it > 10}
    numbers.any { it < 20}

    // Task 5c
    printSubtaskIntro("5b")
    val mapMarks = mapOf("Dru" to 35, "Jeremy" to 32, "Zachary" to 29, "Erik" to 25, "John" to 22)

    mapMarks.mapValues {
        when (it.value) {
            in 35..37 -> { println("${it.key}'s mark is 7") }
            in 32..34 -> { println("${it.key}'s mark is 6") }
            in 29..31 -> { println("${it.key}'s mark is 5") }
            in 25..28 -> { println("${it.key}'s mark is 4") }
            in 22..24 -> { println("${it.key}'s mark is 3") }
            in 19..21 -> { println("${it.key}'s mark is 2") }
            in 0..18 -> { println("${it.key}'s - mark is 1") }
            else -> println("${it.key} the smartest")
        }
    }
}