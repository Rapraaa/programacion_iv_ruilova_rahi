class Vehiculo {
    var modelo = ""
    var kilometraje = 0
}

class Herramienta(var tipo: String, var usos: Int = 0) {
    fun usar() {
        println("Usando la herramienta en el taller")
    }

    fun ruilovaPuedeReparar(potencia: Int = 0) {
        val fuerza: Int = potencia * usos
        if (fuerza > 0) {
            println("Herramienta $tipo tiene fuerza para reparar")
        } else {
            println("Herramienta $tipo no tiene fuerza para reparar")
        }
    }
}

fun main() {
    val vehiculo1 = Vehiculo()
    vehiculo1.modelo = "Toyota Hilux"
    val vehiculo2 = Vehiculo()
    vehiculo2.modelo = "Kia Rio"
    vehiculo2.kilometraje = 45000
    println("${vehiculo1.modelo}: ${vehiculo1.kilometraje} km")
    println("${vehiculo2.modelo}: ${vehiculo2.kilometraje} km")
    val herramienta1 = Herramienta("Pistola de impacto", 5)
    val herramienta2 = Herramienta("Gata hidraulica", 15)
    herramienta1.usar()
    herramienta2.usar()
    println(herramienta1.tipo)
    println(herramienta2.tipo)
    herramienta1.ruilovaPuedeReparar(4)
    herramienta2.ruilovaPuedeReparar()
}
