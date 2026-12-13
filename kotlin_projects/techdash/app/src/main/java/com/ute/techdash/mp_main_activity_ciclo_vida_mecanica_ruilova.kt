package com.ute.techdash

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.ute.techdash.ui.theme.TechDashTheme

class MpMainActivityCicloVida : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Log.d("CicloVidaTaller", "onCreate")
        setContent {
            TechDashTheme {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Taller Ruilova: rota la pantalla y observa Logcat")
                }
            }
        }
    }
    override fun onStart()   { super.onStart();   Log.d("CicloVidaTaller", "onStart") }
    override fun onResume()  { super.onResume();  Log.d("CicloVidaTaller", "onResume") }
    override fun onPause()   { super.onPause();   Log.d("CicloVidaTaller", "onPause") }
    override fun onStop()    { super.onStop();    Log.d("CicloVidaTaller", "onStop") }
    override fun onDestroy() { super.onDestroy(); Log.d("CicloVidaTaller", "onDestroy") }
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.d("CicloVidaTaller", "onSaveInstanceState")
    }
}
