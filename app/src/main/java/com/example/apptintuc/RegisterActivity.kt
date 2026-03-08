package com.example.apptintuc

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat.startActivity
import com.example.apptintuc.ui.theme.ApptintucTheme

class RegisterActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CreateFormRegister()
            }
        }
    }
}
@Composable
fun CreateFormRegister() {
    var ma by remember() { mutableStateOf("") }
    var ten by remember { mutableStateOf("") }
    var tuoi by remember() { mutableStateOf("0") }
    var mk by remember() {mutableStateOf("")}
    var message by remember() {mutableStateOf("")}
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Form Register",
            modifier = Modifier.padding(16.dp),
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp
        )
        Spacer(modifier = Modifier.height(20.dp))
        TextField(
            value = ma,
            onValueChange = {ma=it},
            label = {Text("Input ID")},
        )
        Spacer(modifier = Modifier.height(10.dp))
        TextField(
            value = ten,
            onValueChange = {ten=it},
            label = {Text("Input name")},
        )
        Spacer(modifier = Modifier.height(10.dp))
        TextField(
            value = tuoi,
            onValueChange = {tuoi=it},
            label = {Text("Input Age")},
        )
        Spacer(modifier = Modifier.height(10.dp))
        TextField(
            value = mk,
            onValueChange = { mk = it },
            label = { Text("Input Password")},
        )
        Spacer(modifier = Modifier.height(10.dp))
        var context = LocalContext.current
        Button(onClick = {
            var intent = Intent(context, DetailStudentActivity::class.java)
            var st = Student(ma,ten,tuoi.toInt(),mk)
            intent.putExtra("st",st)
            startActivity(context,intent,null)
            /*var viewModel = StudentViewModel()
            message = viewModel.checkCreateStudent(ma,ten,tuoi.toInt(),mk)*/
        }) {Text("Register") }
        Text(message)
    }
}