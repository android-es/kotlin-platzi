package class9

var name: String = "default"

fun main() {
    //saludarUsuario()
    saludarUsuario("Juan\n\n\n")

    noReciboNoDevuelvo()
    println(noReciboSiDevuelvo())
    siReciboNoDevuelvo("Tercera")
    println(name)
    println(siReciboSiDevuelvo("Cuarta"))
}

fun saludarUsuario(nombre: String = "Usuario") {
    println("Hola, $nombre")
}

fun noReciboNoDevuelvo() {
    println("hola, soy noReciboNoDevuelvo")
}

fun noReciboSiDevuelvo(): String {
    val myName: String = name
    return myName
}

fun siReciboNoDevuelvo(n: String) {
    name = n
}

fun siReciboSiDevuelvo(n: String = "Sin nombre"): String {
    name = n
    return name
}
