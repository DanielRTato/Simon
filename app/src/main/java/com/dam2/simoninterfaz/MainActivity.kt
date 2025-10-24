package com.dam2.simoninterfaz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val mvm: MyViewModel = MyViewModel()
        enableEdgeToEdge()
        setContent {
            IU(mvm)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunPreview() {
    Surface(color = Color(0xFF4929B4), modifier = Modifier.fillMaxSize()) {
        IU(MyViewModel())
    }
}
