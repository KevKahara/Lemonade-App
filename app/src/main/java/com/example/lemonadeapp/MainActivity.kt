package com.example.lemonadeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.lemonadeapp.ui.theme.LemonadeAppTheme
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LemonadeApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoHeader() {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {Text(text = "Lemonade", fontSize = 24.sp)},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Yellow,
                    titleContentColor = Color.Black
                )
            )
        }
    ) { innerPadding -> Modifier.padding(innerPadding)}
}

@Preview
@Composable
fun LemonadeApp(modifier: Modifier = Modifier) {
    LemonadeImageAndText()
}

@Composable
fun LemonadeImageAndText(modifier: Modifier = Modifier) {
    Box(modifier = modifier)  {
        InfoHeader()

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            //Current user screen
            var currentScreen by remember { mutableStateOf(1) }

            //Screen 2 taps
            var clickCount by remember { mutableStateOf(0) }

            //Click target for the second string
            val requiredClicksForScreen2 = 3

            val imageRes = when (currentScreen) {
                1 -> R.drawable.lemon_tree
                2 -> R.drawable.lemon_squeeze
                3 -> R.drawable.lemon_drink
                else -> R.drawable.lemon_restart
            }

            val instructionText = when (imageRes) {
                1 -> R.string.lemon_tree_CDesc
                2 -> R.string.lemon_squeeze_CDesc
                3 -> R.string.glass_of_lemonade_CDesc
                else -> R.string.lemon_restart_CDesc
            }

            Image(
                painter = painterResource(imageRes),
                contentDescription = stringResource(instructionText),
                modifier = Modifier.clickable {

                    when(currentScreen) {
                       1 -> {
                           //When clicked move to step 2
                           currentScreen = 2
                       }

                        2 -> {
                            //Increment the click count until the required number of clicks is meet
                            clickCount++
                            if(clickCount >= requiredClicksForScreen2) {
                                currentScreen = 3
                            }
                        }

                        3 -> {
                            //When clicked move to step 4
                            currentScreen = 4
                        }

                        4 -> {
                            //When clicked move back to step 1
                            currentScreen = 1
                        }
                    }
                }
                    .border(
                        width = 4.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(8.dp),
                    )
                    .padding(32.dp)
            )
            Spacer(Modifier.height(18.dp))
            Text(
                text = stringResource(R.string.lemon_tree),
                fontSize = 20.sp
            )
        }
    }
}