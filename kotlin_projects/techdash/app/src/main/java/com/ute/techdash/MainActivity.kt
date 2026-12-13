package com.ute.techdash

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ute.techdash.ui.MpTallerDashNavGraph
import com.ute.techdash.ui.TechDashNavGraph
import com.ute.techdash.ui.multimedia.MpPantallaMultimedia
import com.ute.techdash.ui.permisos.MpPantallaPermisos
import com.ute.techdash.ui.theme.TechDashTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TechDashTheme {
                // MP taller mecánico:
                //MpTallerDashNavGraph()
                //MpPantallaMultimedia()
                //MpPantallaPermisos()
                TechDashNavGraph()
            }
        }
    }
}
