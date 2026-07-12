package class12

fun main() {
    /*
    val emails = arrayOf("ana@empresa.com", "brandon@empresa.com", "carolina@empresa.com", "daniel@empresa.com")
    val cantidadDeCorreos = arrayOf(1, 15, 50, 100)

    println(emails[0])
    println(emails.get(1))
    emails.set(3, "actualizacion@correo.com")

    println("La lista de correos es: ${emails.joinToString()}")
    println("El tamaño del array es: ${emails.size}\n\n")

    val nuevaListaDeEmails = mutableListOf<String>()
    println("nuevaListaDeEmails: ${nuevaListaDeEmails.joinToString()}, tamaño: ${nuevaListaDeEmails.size}")
    nuevaListaDeEmails.addAll(
        elements = arrayOf("ana@empresa.com", "brandon@empresa.com", "carolina@empresa.com", "daniel@empresa.com"))
    println("nuevaListaDeEmails: ${nuevaListaDeEmails.joinToString()}, tamaño: ${nuevaListaDeEmails.size}")

    nuevaListaDeEmails.remove("brandon@empresa.com")
    println("nuevaListaDeEmails: ${nuevaListaDeEmails.joinToString()}, tamaño: ${nuevaListaDeEmails.size}")

    nuevaListaDeEmails.add(1, "brandon@empresa.com")
    println("nuevaListaDeEmails: ${nuevaListaDeEmails.joinToString()}, tamaño: ${nuevaListaDeEmails.size}")
*/

    /*
    val listOfEmails =listOf<String>(
        "ana@empresa.com", "brandon@empresa.com", "carolina@empresa.com", "daniel@empresa.com")

    val nuevaLista = listOfEmails.subList(1, 2)
    println("\nNueva lista de emails: ${nuevaLista.joinToString()}, tamaño: ${nuevaLista.size}")

    val primerElemento = listOfEmails.first()
    println(primerElemento)

    val indiceUltimoElemento = listOfEmails.lastIndex
    val ultimoElemento = listOfEmails.last()
    println("último: $ultimoElemento, y su índice: ${indiceUltimoElemento}")
    */


    var asuntosEmails = mutableListOf<String>("uno", "dos", "tres")
    println("${asuntosEmails.joinToString()}, tamaño: ${asuntosEmails.size}")
    asuntosEmails.set(1, "otro")
    println("${asuntosEmails.joinToString()}, tamaño: ${asuntosEmails.size}")
    asuntosEmails.removeFirst()
    println("${asuntosEmails.joinToString()}, tamaño: ${asuntosEmails.size}")



}