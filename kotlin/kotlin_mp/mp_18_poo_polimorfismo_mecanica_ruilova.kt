open class MecanicoGeneral {
    open fun realizarTrabajo() {
        println("Realizando revision general")
    }
}

class MecanicoFrenos : MecanicoGeneral() {
    override fun realizarTrabajo() {
        println("Cambiando pastillas de freno")
    }
}

class MecanicoMotor : MecanicoGeneral() {
    override fun realizarTrabajo() {
        println("Reparando el motor")
    }
}

fun main() {
    val mecanico1 = MecanicoFrenos()
    val mecanico2 = MecanicoMotor()
    mecanico1.realizarTrabajo()
    mecanico2.realizarTrabajo()
}
