package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    app(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun head(modifier: Modifier = Modifier){
    Row(modifier = Modifier
        .fillMaxWidth()
        .background(Color.Yellow)
        .padding(top = 55.dp, bottom = 25.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ){
        Text(text = "Lemonade",
            fontSize = 20.sp,
            fontWeight = Bold)
    }
}

@Composable
fun app(modifier: Modifier = Modifier){
    var step by remember { mutableStateOf(1) }
    var squeeze by remember { mutableStateOf(0) }

    when (step) {
        1 -> window(
            descripcion = stringResource(R.string.description_1),
            texto = stringResource(R.string.text_one),
            imagen = painterResource(R.drawable.lemon_tree),
            onImageClick = {
                step = 2
                squeeze = (2..4).random()
            }
        )

        2 -> window(
            descripcion = stringResource(R.string.description_2),
            texto = stringResource(R.string.text_two),
            imagen = painterResource(R.drawable.lemon_squeeze),
            onImageClick = {
                squeeze--
                if (squeeze == 0) {
                    step = 3
                }
            }
        )

        3 -> window(
            descripcion = stringResource(R.string.description_3),
            texto = stringResource(R.string.text_three),
            imagen = painterResource(R.drawable.lemon_drink),
            onImageClick = {
                step = 4
            }
        )

        4 -> window(
            descripcion = stringResource(R.string.description_4),
            texto = stringResource(R.string.text_four),
            imagen = painterResource(R.drawable.lemon_restart),
            onImageClick = {
                step = 1
            }
        )
    }
}

@Composable
fun window(
    modifier: Modifier = Modifier,
    texto: String,
    descripcion: String,
    imagen: Painter,
    onImageClick: () -> Unit,
){
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        head(modifier.weight(1f))
        Column(
            modifier
            .weight(9f),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = onImageClick,
                shape = RoundedCornerShape(50.dp)
            ) {
                Image(painter = imagen,
                    contentDescription = descripcion
                    )
            }
            Spacer(modifier = Modifier.height(18.dp))
            Text(text = texto)

        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LemonadeTheme {
       app(

       )
    }
}