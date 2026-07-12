package class13

fun main() {
    /*
    var emailPendientes = 0

    while (emailPendientes > 0) {
        println("Procesando, quedan $emailPendientes")
        emailPendientes--
    }

    var intentos = 0

    do {
        intentos++
        println("Intento de envío de correo: $intentos")
    } while (intentos < 4)


    for (i in 0..5)
        println("valor: $i")

    println()

    for (i in 5 downTo 0)
        println("valor: $i")
    println()

    for (i in 0..10 step 2)
        println("valor: $i")
    */

    val emails = arrayOf("ana@empresa.com", "brandon@empresa.com", "carolina@empresa.com")
    var correctos = 0
    for (e in emails) {
        println("Correo actual: $e")
        if (e.contains("@")) {correctos++}
    }

    println("correctos: $correctos")
}