fun main() {
    // одномерный массив
    val number = Array(10) { it + 1 }

    println("a)${number.joinToString()}")

    println("введите число которому надо найти кратные ")
    var divisor = readln().toInt()
    println("Ваше число: ${divisor}")

    var sumMult = 0
    for (i in number)
        if (i % divisor == 0) {
            sumMult += divisor
        }
    println("b) $divisor: $sumMult")

    var sumA = 0
    for (i in number) {
        sumA += i
    }
    oiuhuh
    var totalSum = sumA + sumMult
    println("в) сумма нечетных элементов sum = $sumA + сумма кратных $divisor ($sumMult) = $totalSum")
}