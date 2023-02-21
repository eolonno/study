/**
Определение переменных и констант
    a.  Определите несколько переменных с val и var с явным
        указанием типа и без (Int, Double, String) на уровне файла.
    b.  Выполните преобразования переменных, выведите
        значения на консоль через строковый литерал с текстом и с
        ссылкой на переменные.
    c.  Объявите константу и переменную типа Int? Введите с
        консоли число (или пустую строку).
 **/
fun task2() {
    printTaskIntro(2)

    // Explicit typing
    val constDouble1: Double = 10.1
    val constInt1: Int = 10
    val constString1: String = "string"

    var varDouble1: Double = 11.1
    var varInt1: Int = 11
    var varString1: String =  "string"

    // Implicit typing
    val constDouble2 = 10.1
    val constInt2 = 10
    val constString2 = "string"

    var varDouble2 = 11.1
    var varInt2 = 11
    var varString2 =  "string"

    // Print something and some simple calculations
    println("constDouble1 + varInt2 = ${constDouble1 + varInt2}")

    varDouble2 = varInt1 + varInt2 / varDouble1;

    println("New varDouble2: $varDouble2")

    // Nullable values
    print("Type blank line or int here: ")
    val nullableInt: Int? = readln().toIntOrNull()
    println("Your input: $nullableInt")
}