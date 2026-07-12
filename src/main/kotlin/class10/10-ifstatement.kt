package class10

fun main() {
    /*
    val email = leerEmail()
    if (email.contains("@"))
        println("Email con formato válido")
    else
        println("Email no válido")
     */

    var password: String = leerPassword()
    val nivelSeguridadPassword = if (password.length >= 8) {
        "alto"
    }
    else if (password.length >= 6) {
        "medio"
    }
    else {
        "bajo"
    }
    println("nivelSeguridadPassword $nivelSeguridadPassword")
}

fun leerEmail(): String {
    println("Dame tu correo")
    val email: String = readln().trim() ?: "Sin email"

    return email
}

fun leerPassword(): String {
    println("Dame tu password")
    val password: String = readln().trim() ?: "Sin password"

    return password
}