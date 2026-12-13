package com.ute.techdash.ui
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ute.techdash.ui.ajustes.MpPantallaAjustes
import com.ute.techdash.ui.hardware.MpDashboardHardware
import com.ute.techdash.ui.hardware.gps.MpPantallaGPS
import com.ute.techdash.ui.hardware.sensores.MpPantallaSensores

@Composable
fun MpTallerDashNavGraph() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "dashboard") {
        composable("dashboard") { MpPantallaDashboard(navController) }
        composable("gps")       { MpPantallaGPS() }
        composable("sensores")  { MpPantallaSensores() }
        composable("hardware")  { MpDashboardHardware() }
        composable("ajustes")   { MpPantallaAjustes() }    // ← nuevo (p19)
    }
}
