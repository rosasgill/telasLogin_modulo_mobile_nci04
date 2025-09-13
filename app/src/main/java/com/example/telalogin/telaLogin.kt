package com.example.telalogin

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.telalogin.ui.theme.Azul10
import com.example.telalogin.ui.theme.Purple40

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaLogin(navController: NavController){
    var username by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { "" },
                modifier = Modifier.height(30.dp),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Purple40
                )
            )
        },


    ) { innerPadding ->
        ConstraintLayout (
            modifier = Modifier
                .padding(innerPadding)
                .padding(20.dp)
                .fillMaxSize()
        ){
            val (userField, passField, loginButton) = createRefs()

            OutlinedTextField(
                value = username,
                onValueChange = {username = it},
                label = {Text("Username")},
                modifier = Modifier.fillMaxWidth()
                    .constrainAs(userField){
                        top.linkTo(anchor = parent.top, margin = 200.dp)
                        start.linkTo(anchor = parent.start)
                        end.linkTo(anchor = parent.end)
                    }
            )
            OutlinedTextField(
                value = senha,
                onValueChange = { senha = it},
                label = { Text("Senha") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
                    .constrainAs(passField){
                        top.linkTo(anchor = userField.bottom, margin = 16.dp)
                        start.linkTo(anchor = parent.start)
                        end.linkTo(anchor = parent.end)
                    }
            )
            Button(onClick = {navController.navigate("telaInicial")},
                modifier = Modifier.width(250.dp)
                    .size(50.dp)
                    .height(56.dp)
                    .constrainAs(loginButton){
                        top.linkTo(anchor = passField.bottom, margin = 32.dp)
                        start.linkTo(anchor = parent.start)
                        end.linkTo(anchor = parent.end)
                    }, shape = RoundedCornerShape(30.dp)

            ) {
                Text("Login")
            }

        }
    }

}

@Preview
@Composable
fun PreviewTelaLogin(){
    val navController = rememberNavController()
    TelaLogin(navController)

}