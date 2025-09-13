package com.example.telalogin

import android.R
import androidx.compose.animation.VectorConverter
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.telalogin.ui.theme.Azul10
import com.example.telalogin.ui.theme.Purple40
import com.example.telalogin.ui.theme.PurpleGrey40

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaInicial(navController: NavController){
    Scaffold (
        topBar ={
            TopAppBar(title = {""},
                     modifier = Modifier.height(30.dp) ,
                     colors = TopAppBarDefaults.topAppBarColors(
                         containerColor = Purple40
                     )
            )
        },



    ){ innerPadding ->
        ConstraintLayout (
            modifier = Modifier.padding(100.dp).fillMaxSize()
        ) {
            val (text, button) = createRefs()

            Text(
                text = "Bem-vindo",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.constrainAs(text){
                    top.linkTo(anchor = parent.top, margin = 200.dp)
                    start.linkTo(anchor = parent.start)
                    end.linkTo(anchor = parent.end)
                }

            )

            Button(onClick = {navController.navigate("telaLogin")},
                   modifier = Modifier.width(250.dp)
                       .size(50.dp)
                       .constrainAs(button){
                       top.linkTo(anchor = text.bottom, margin = 32.dp)
                       start.linkTo(anchor = parent.start)
                       end.linkTo(anchor = parent.end)
                   }, shape = RoundedCornerShape(0.dp),
                ) {
                 Text("Login")
            }

        }
    }
}

@Preview
@Composable
fun PreviewTelaInicial(){
    val navController = rememberNavController()
    TelaInicial(navController)

}