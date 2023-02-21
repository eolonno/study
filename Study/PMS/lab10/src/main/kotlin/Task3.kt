import java.util.regex.Pattern

fun task3() {
    printTaskIntro(3)

    // A task
    printSubtaskIntro("3a")
    val login = "yahor.anikeyenka@gmail.com"
    val password = "123456"

    println("Login: $login")
    println("Password: $password")
    println("Is credentials valid: ${isValid(login, password)}")

    // B task
    printSubtaskIntro("3b")
    val day1 = "01.01"
    val day2 = "12.12"
    val day3 = "07.01"

    println("Day1: ${getHoliday(day1) ?: "Nothing"}")
    println("Day2: ${getHoliday(day2) ?: "Nothing"}")
    println("Day3: ${getHoliday(day3) ?: "Nothing"}")

    // C task
    printSubtaskIntro("3c")
    println("doOperation(12, 14, '+'): ${doOperation(12, 14, '+')}")
    println("doOperation(12, 14, '-'): ${doOperation(12, 14, '-')}")
    println("doOperation(12, 14, '*'): ${doOperation(12, 14, '*')}")
    println("doOperation(12, 14, '/'): ${doOperation(12, 14, '/')}")
    println("doOperation(12, 14, 'l'): ${doOperation(12, 14, 'l')}")

    // D task
    printSubtaskIntro("3d")
    println("indexOfMax(intArrayOf(12, 14, 15)): ${indexOfMax(intArrayOf(12, 14, 15))}")
    println("indexOfMax(intArrayOf()): ${indexOfMax(intArrayOf())}")
    println("indexOfMax(intArrayOf(-12, 0, 2)): ${indexOfMax(intArrayOf(-12, 0, 2))}\n")

    println("intArrayOf(12, 14, 15).indexOfMax(): ${intArrayOf(12, 14, 15).indexOfMax()}")
    println("intArrayOf().indexOfMax(): ${intArrayOf().indexOfMax()}")
    println("intArrayOf(-12, 0, 2).indexOfMax(): ${intArrayOf(-12, 0, 2).indexOfMax()}")

    // C task
    printSubtaskIntro("3c")
    println("\"aabba\".coincidence(\"a\"): ${"aabba".coincidence("a")}")
    println("\"Hello World!\".coincidence(\"ll\"): ${"Hello World!".coincidence("ll")}")
    println("\"Hehehehe ahaha\".coincidence(\"he\"): ${"Hehehehe ahaha".coincidence("he")}")
}

// region IsValid

/**
    a.  Напишите функцию isValid проверки корректности ввода
        логина – пароля (параметры функции). Логин должно
        иметь формат email. Пароль от 6 до 12 символов, без
        пробелов. Логин-пароль не могут быть пустыми. Для этой
        проверки напишите локальную функцию
        notNull.Функция notNull должна иметь тело-выражение
        (без блока) на основе if.
**/
fun isValid(login: String, password: String): Boolean {
    // Stupidest function I've ever written
    fun IsEmpty(str: String): Boolean{
        return !str.isBlank();
    }

    // Stupid checks :)
    if(!isEmailValid(login) and IsEmpty(login))
    {
        println("Login is not valid due to it must be email.")
        return false
    }
    if((password.length !in 6..12) and IsEmpty(password))
    {
        println("Login is not valid due to it must be email.")
        return false
    }

    return true
}

fun isEmailValid(email: String): Boolean {
    return Pattern.compile(
        "^(([\\w-]+\\.)+[\\w-]+|([a-zA-Z]|[\\w-]{2,}))@"
                + "((([0-1]?[0-9]{1,2}|25[0-5]|2[0-4][0-9])\\.([0-1]?"
                + "[0-9]{1,2}|25[0-5]|2[0-4][0-9])\\."
                + "([0-1]?[0-9]{1,2}|25[0-5]|2[0-4][0-9])\\.([0-1]?"
                + "[0-9]{1,2}|25[0-5]|2[0-4][0-9]))|"
                + "([a-zA-Z]+[\\w-]+\\.)+[a-zA-Z]{2,4})$"
    ).matcher(email).matches()
}

// endregion

// region Holidays

/**
    b.  Задайте через перечисление праздничные дни в году.
        Напишите функцию с использованием when для проверки
        по введенной дате (день, месяц, год) - будний или
        праздничный день. Предусмотрите вариант, когда
        пользователь передал null строку или формат не
        соответствует.
**/

enum class Holiday {
    NewYear, Christmas, NationalDay
}

fun getHoliday(date: String): Holiday? {
    return when (date) {
        "01.01" -> Holiday.NewYear
        "25.12" -> Holiday.Christmas
        "07.01" -> Holiday.Christmas
        "03.07" -> Holiday.NationalDay
        else -> null
    }
}

// endregion

// region doOperation

/**
    c.  Допишите функцию
        fun doOperation (a:Int , b:Int, operation:Char): Double
        Используя конструкцию when, вычислите значение
        операции, указанной в operation. Функция должна
        корректно обрабатывать любую допустимую в Kotlin
        бинарную операцию. Если операция допустима –
        генерируйте исключение. Продемонстрируйте работу
        функции.
 **/

fun doOperation (a:Int , b:Int, operation:Char): Double
{
    if (operation != '+' && operation != '-' && operation != '*' && operation != '/')
        //throw Exception()
        return 0.0
    return when (operation) {
        '+' -> a.toDouble() + b.toDouble()
        '-' -> a.toDouble() - b.toDouble()
        '*' -> a.toDouble() * b.toDouble()
        '/' -> a.toDouble() / b.toDouble()
        else -> 0.0
    }
}

// endregion

// region Extension method

/**
    d.  Реализуйте функцию indexOfMax (), чтобы она возвращала
        индекс самого большого элемента в массиве, или null, если
        массив пуст или таких элементов несколько. Сделайте ее
        потом функцией расширения для IntArray
        fun indexOfMax(a: IntArray): Int? {}
**/

fun indexOfMax(a: IntArray): Int? {
    val maxElem: Int? = a.maxOrNull();
    return maxElem;
}

// Extension method
@JvmName("indexOfMax1")
fun IntArray.indexOfMax(): Int? {
    val maxElem: Int? = this.maxOrNull();
    return maxElem;
}

// endregion

// region coincidence

/**
    e.  Напишите функцию расширения coincidence для String,
        которая проверяет сколько позиций совпало со строкой
        перегаданной в аргументе и возвращает количество
        совпавших символов.
 **/

fun String.coincidence(str: String): Int {
    return (this.length - this.replace(str, "").length) / str.length;
}

// endregion