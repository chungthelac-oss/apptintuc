package com.example.apptintuc

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat.startActivity
import com.example.apptintuc.ui.theme.ApptintucTheme
import java.nio.file.WatchEvent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CreateFormLogin()
            }
        }
    }
}
@Composable
fun CreateFormLogin() {
    var username by remember() { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var isVisible by remember() { mutableStateOf(true)}
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Form Login",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(10.dp))
        TextField(
            value = username,
            onValueChange = {username=it},
            label = {Text("Input Username")}
        )
        Spacer(modifier = Modifier.height(10.dp))
        TextField(
            value = password,
            onValueChange = {password=it},
            label = {Text("Input Password")},
            visualTransformation = if(isVisible) PasswordVisualTransformation()
            else VisualTransformation.None
        )
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            if(password.isEmpty())
            Checkbox(
                checked = isVisible,
                onCheckedChange = {isVisible=it},
                enabled = false
            )
            else
                Checkbox(
                checked = isVisible,
                onCheckedChange = {isVisible=!isVisible},
                enabled = true
            )
            Text("Show Password")
        }
        Spacer(modifier = Modifier.height(10.dp))
        Row() {
            var context = LocalContext.current
            Button({
                if(username.isEmpty() || password.isEmpty())
                    message = "vui long nhap day du thong tin"
                else if(username=="admin" && password=="123")
                    message = "dang nhap thanh cong. xin chao: $username"
                else
                    message ="dang nhap that bai"
                Toast.makeText(context,message,Toast.LENGTH_SHORT).show()
            }) {Text("Login")}
            Button({
                var intent = Intent(context, RegisterActivity::class.java)
                startActivity(context,intent,null)
            }) {Text("Register") }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(message)
    }
}
@Composable
fun ExBox() {
    Box() {
        Text("Hello kotlin, I am box" )
        Button(onClick = {}) {
            Text("Button")
        }
    }
}
@Composable
fun ExRow() {
    Row() {
        Button({}){
            Text("A")
        }
        Button({}){
            Text("B")
        }
        Button({}){
            Text("C")
        }
    }
}
@Composable
fun ExColumn() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(30.dp).background(Color.Blue),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button({}){
            Text("Button1")
        }
        Button({}){
            Text("Button2")
        }
        Button({}){
            Text("Button3")
        }
    }
}
