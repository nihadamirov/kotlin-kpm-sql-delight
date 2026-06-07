package com.kotlin_kmp_sqldelight

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            App(
                databaseDriverFactory = DatabaseDriverFactory(this@MainActivity),
            )
        }
    }
}

//@Preview
//@Composable
//fun AppAndroidPreview() {
//    App(
//        databaseDriverFactory = DatabaseDriverFactory()
//    )
//}
