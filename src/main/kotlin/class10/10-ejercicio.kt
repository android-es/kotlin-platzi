package class10

fun main() {
    val email = leerEmail()
    println(clasificarEmail(email))
}

fun clasificarEmail(e: String = "sin email"): String {
    return if (e.contains("admin")) {
        /*return*/ "administrador"
    }
    else if (e.contains("instructor")) {
        /*return*/ "profesor"
    }
    else if (e.contains("my")) {
        /*return*/ "estudiante"
    }
    else {
        /*return*/ "no es correo válido"
    }
}

fun leerEmail2(): String {
    println("Dame tu correo")
    val email: String = readln().trim() ?: "Sin email"

    return email
}