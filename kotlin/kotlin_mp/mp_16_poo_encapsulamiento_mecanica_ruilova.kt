class TanqueAceite {
    private var litros = 100

    fun recargar(cantidad: Int) {
        if (cantidad > 0) {
            litros += cantidad
        } else {
            println("Cantidad no valida")
        }
    }

    fun mostrarLitros() {
        println("Litros de aceite: $litros")
    }

    fun asignarLitros(cantidad: Int) {
        litros = cantidad
    }
}

fun main() {
    val tanque1 = TanqueAceite()
    tanque1.recargar(50)
    tanque1.mostrarLitros()
    tanque1.asignarLitros(500)
    tanque1.mostrarLitros()
}
