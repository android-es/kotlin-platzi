package class9

fun main() {
    println(leerDatosCompletos())
}

fun leerDatosCompletos(): String {
    println("Dame tu nombre")
    val nombre: String = readln().trim() ?: "Sin nombre"

    println("Dame tu email")
    val email: String = readln().trim() ?: "Sin email"


    return "Nombre: $nombre, Email: $email"
}