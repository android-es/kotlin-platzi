package class7

fun main() {
    var emailObligatorio: String = "user@email.com"
    //emailObligatorio = null

    //un String que podría llegar a ser null String?
    var emailOpcional: String? = null

    //emailOpcional = "correo_opcional@mail.com"

    println(emailObligatorio)
    println(emailOpcional)

    val longitudEmail = emailOpcional?.length ?: 0

    println("la longitud del correo es: $longitudEmail")



    println("\n\nEJERCICIO")
    println("Crea variables para: email (obligatorio), nombre (opcional)")
    println("Usa: ? para mostrar 'Anónimo' si nombre es null")
    println("Usa: ? para obtener la longitud del nombre de forma segura")

    var email: String = "johann@mail.com"
    var nombre: String? = null

    val nombreMostrar = nombre ?: "Anónimo"
    val longitudNombre = nombre?.length ?: 0

    println("email: $email")
    println("nombre: $nombreMostrar y su longitud es: $longitudNombre")

}