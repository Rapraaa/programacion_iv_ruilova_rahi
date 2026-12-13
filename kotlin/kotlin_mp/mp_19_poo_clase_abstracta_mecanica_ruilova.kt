abstract class EquipoTaller {
    abstract fun activar()
}

class Elevador : EquipoTaller() {
    override fun activar() {
        println("Elevando el vehiculo")
    }
}

class Compresor : EquipoTaller() {
    override fun activar() {
        println("Activando compresor de aire")
    }
}

fun main() {
    val elevador = Elevador()
    elevador.activar()
    val compresor = Compresor()
    compresor.activar()
    // error: cannot create an instance of an abstract class
    // val equipo = EquipoTaller()
}
