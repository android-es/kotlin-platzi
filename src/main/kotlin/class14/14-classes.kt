package class14

class Email(
    val asunto: String,
    val remitente: String,
    val mensaje: String
) {
    var leido: Boolean = false

    fun marcarComoLeido() {
        leido = true
    }

    fun marcarComoNoLeido() {
        leido = false
    }

    fun mostrarInfo() {
        println("De: $remitente | Asunto: $asunto | Leido: $leido")
    }
}

class BandejaEmails {
    val emails = mutableListOf<Email>()

    fun agregarEmail(email: Email) {
        emails.add(email)
    }

    fun contarNoLeidos(): Int {
        var contador: Int = 0
        for (e in emails) {
            if (!e.leido)
                contador++
        }
        return contador
    }
}

class Contacto(
    val nombre: String,
    val email: String
) {
    fun mostrarContacto() {
        println("nombre: $nombre")
        println("email: $email")
    }
}

fun main() {
    val email1 = Email(
        remitente = "carlos@mail.com",
        asunto = "Reunión viernes",
        mensaje = "No olvides la reunión con el proveedor"
    )

    val email2 = Email(
        remitente = "daniela@mail.com",
        asunto = "sesión onb",
        mensaje = "sala virtual 1042"
    )

    val email3 = Email(
        remitente = "ernesto@mail.com",
        asunto = "reu con IN",
        mensaje = "sala 5"
    )

    //email1.marcarComoLeido()

    val bandejaDeEmails = BandejaEmails()

    bandejaDeEmails.agregarEmail(email1)
    bandejaDeEmails.agregarEmail(email2)
    bandejaDeEmails.agregarEmail(email3)

    println("Faltan por leer: ${bandejaDeEmails.contarNoLeidos()}")

    var contacto1 = Contacto(email = email1.remitente, nombre = "Carlos")

    println(contacto1.mostrarContacto())
}