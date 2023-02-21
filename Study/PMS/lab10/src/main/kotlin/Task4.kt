fun task4(){
    printTaskIntro(4)

    // Task A
    printSubtaskIntro("4a")
    println("factorialRange(10): ${factorialRange(10)}")
    println("factorialRecursive(10): ${factorialRecursive(10)}")

    // Task B
    printSubtaskIntro("4b")
    println("isPrime(5): ${isPrime(5)}")
    println("isPrime(10): ${isPrime(10)}")
    println("isPrime(11): ${isPrime(11)}")
}

// region Factorial

fun factorialRange(n: Int): Double {
    var sum = 1.0

    for(num in 1..n)
    {
        sum *= num
    }

    return sum
}

fun factorialRecursive(n: Int): Double {
    return if (n < 2) 1.0 else n * factorialRecursive(n - 1)
}

// endregion

fun isPrime(num: Int): Boolean {
    var flag = false

    for (i in 2..num / 2) {
        if (num % i == 0) {
            flag = true
            break
        }
    }

    return !flag;
}