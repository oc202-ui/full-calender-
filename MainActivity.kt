
package com.example.fullcalendar
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import java.time.*

class MainActivity: ComponentActivity(){
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  setContent {
    MaterialTheme{
      CalendarApp()
    }
  }
 }

 @Composable
 fun CalendarApp(){
   var currentDate by remember { mutableStateOf(LocalDate.now()) }
   Text("Full Calendar Placeholder with year-month-day navigation")
 }
}
