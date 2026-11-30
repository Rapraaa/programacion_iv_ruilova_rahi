open class VehiculoTaller(val modelo: String) {
    fun mostrarModelo() {
        println("Vehiculo: $modelo")
    }
}

class Camioneta(modelo: String, val capacidadCarga: Int) : VehiculoTaller(modelo) {
    fun mostrarCapacidad() {
        println("Capacidad de carga: $capacidadCarga kg")
    }
}

fun main() {
    val camioneta = Camioneta("Toyota Hilux", 1000)
    camioneta.mostrarModelo()
    camioneta.mostrarCapacidad()
}
