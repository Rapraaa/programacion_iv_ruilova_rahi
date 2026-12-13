package com.ute.techdash.ui.hardware.sensores
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.map

// Datos de cada sensor
data class MpDatoAcelerometro(val x: Float, val y: Float, val z: Float) {
    val magnitud get() = Math.sqrt((x*x + y*y + z*z).toDouble()).toFloat()
    val inclinacion get() = Math.toDegrees(Math.atan2(y.toDouble(), x.toDouble())).toFloat()
}

data class MpDatoGiroscopio(val x: Float, val y: Float, val z: Float)

data class MpDatoLuz(val lux: Float) {
    val descripcion get() = when {
        lux < 10    -> "Taller a oscuras"
        lux < 100   -> "Taller con poca luz"
        lux < 1000  -> "Taller iluminado"
        lux < 10000 -> "Patio nublado"
        else        -> "Patio a pleno sol"
    }
}

// Repositorio genérico de sensores
class MpSensoresRepository(context: Context) {

    private val sensorManager =
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager

    // Flow para cualquier tipo de sensor
    private fun sensorFlow(tipoSensor: Int): Flow<FloatArray> = callbackFlow {
        val sensor = sensorManager.getDefaultSensor(tipoSensor)
            ?: run { close(Exception("Sensor $tipoSensor no disponible")); return@callbackFlow }

        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                trySend(event.values.clone())
            }
            override fun onAccuracyChanged(sensor: Sensor, accuracy: Int) {}
        }

        sensorManager.registerListener(
            listener,
            sensor,
            SensorManager.SENSOR_DELAY_UI   // ~60ms — suficiente para UI
        )

        awaitClose {
            sensorManager.unregisterListener(listener)
        }
    }

    fun acelerometroFlow(): Flow<MpDatoAcelerometro> =
        sensorFlow(Sensor.TYPE_ACCELEROMETER).map { v ->
            MpDatoAcelerometro(v[0], v[1], v[2])
        }

    fun giroscopioFlow(): Flow<MpDatoGiroscopio> =
        sensorFlow(Sensor.TYPE_GYROSCOPE).map { v ->
            MpDatoGiroscopio(v[0], v[1], v[2])
        }

    fun luzAmbienteFlow(): Flow<MpDatoLuz> =
        sensorFlow(Sensor.TYPE_LIGHT).map { v -> MpDatoLuz(v[0]) }

    fun sensorDisponible(tipo: Int): Boolean =
        sensorManager.getDefaultSensor(tipo) != null
}
