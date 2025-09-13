fun main(args: Array<String>) {
    println("Введите 1 число, 2 число и оператор (+, -, *, / ): ")
    var num1 = readln()
    var num2 = readln()
    var oper = readln()

    if (num1 == null || num2 == null){
        println("Введено некоррктное значение")
        return
    }

    if (oper != "+" || oper != "-" || oper != "*" ||oper!= "/") {
        println("Введено некоррктное значение")
        return
    }

    var result = 0.0

        when (oper) {
        "+" -> num1.toDouble() + num2.toDouble()
        "-" -> num1.toDouble() - num2.toDouble()
        "*" -> num1.toDouble() * num2.toDouble()
        "/" ->  if (num2.toDouble() != 0.0) {
            num1.toDouble() / num2.toDouble()
        } else {
            println("Делить на ноль нельзя")
            return
        }

    }

    println("Ht $result")

}