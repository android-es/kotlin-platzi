package class8

fun main() {
    println("escribe tu nombre")
    val nombre: String = readlnOrNull() ?: "Sin nombre"

    println("tu nombre es: ${nombre.trim()}")
}