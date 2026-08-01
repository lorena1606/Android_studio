package com.example.first_proyect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.first_proyect.ui.theme.First_proyectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            First_proyectTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    First_component(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun First_component(modifier: Modifier = Modifier) {
//    Text(
//        modifier = Modifier.fillMaxWidth(),
//        text = "Mi primer texto",
//    )

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center

    ){
        Box(
            modifier = Modifier
                .width(100.dp)
                .height(100.dp)
                .clip(shape = RoundedCornerShape(size = 16.dp))
                .background(color = Color.Red
                ),
            contentAlignment = Alignment.Center
        ){}

        Box(
            modifier = Modifier
                .width(100.dp)
                .height(100.dp)
                .clip(shape = RoundedCornerShape(size = 16.dp))
                .background(color = Color.Blue)
                .align(Alignment.TopStart),
            contentAlignment = Alignment.Center
        ){}

        Box(
            modifier = Modifier
                .width(100.dp)
                .height(100.dp)
                .clip(shape = RoundedCornerShape(size = 16.dp))
                .background(color = Color.Green)
                .align(Alignment.TopEnd),
            contentAlignment = Alignment.Center
        ){}
        Box(
            modifier = Modifier
                .width(100.dp)
                .height(100.dp)
                .clip(shape = RoundedCornerShape(size = 16.dp))
                .background(color = Color.Yellow)
                .align(Alignment.BottomStart),
            contentAlignment = Alignment.Center
        ) {}
        Box(
            modifier = Modifier
                .width(100.dp)
                .height(100.dp)
                .clip(shape = RoundedCornerShape(size = 16.dp))
                .background(color = Color.Magenta)
                .align(Alignment.BottomEnd),
            contentAlignment = Alignment.Center
        ) {}
    }

//    Column(
//        modifier = Modifier.fillMaxSize()
//    ) {
//        repeat(times = 3) { index ->
//        Row(
//            modifier = Modifier.fillMaxWidth().weight(1f),
//            horizontalArrangement = Arrangement.Center,
//            verticalAlignment = Alignment.CenterVertically
//
//        ) {
//            Text(
//                modifier = Modifier,
//                text = "Row $index",
//            )
//        }
//
//    }
}

@Preview(showSystemUi = true)
@Composable
fun Preview_component(){
    First_component()
}



