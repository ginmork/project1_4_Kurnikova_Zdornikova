fun main(args: Array<String>) {
    println("Введите 1 число, 2 число и оператор (+, -, *, / ): ")
    var num1 = readln().toDouble()
    var num2 = readln().toDouble()
    var oper = readln()

    if (num1 == null || num2 == null) {
        println("Введено некоррктное значение")
        return
    }

    if (oper != "+" && oper != "-" && oper != "*" && oper != "/") {
        println("Введено некоррктное значение")
        return
    }

    val result = when (oper) {
        "+" -> num1 + num2
        "-" -> num1 - num2
        "*" -> num1 * num2
        "/" -> if (num2 != 0.0) {
         num1 / num2
        } else {
            println("Делить на ноль нельзя")
            return
        }

        else -> 0.0
    }

    if (result.toString().endsWith(".0")) {
        println("Ответ: ${result.toInt()}")
    } else {
    println("Ответ: $result")
    }
}