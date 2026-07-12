package class11

fun main() {
    val email = "admin@empresa.com"

    val tipoUsuario = when {
        email.contains("admin") -> {
            "administrador"
        }

        email.contains("support") -> "soporte"

        else -> "usuario normal"

    }

    println(tipoUsuario)

    val proveedor = "enterprise"

    when (proveedor) {
        "gmail" -> println("Google")
        "outlook" -> println("Microsoft")
        "yahoo" -> println("Yahoo")
        else -> println("otro")

    }
    //println(proveedor)
}