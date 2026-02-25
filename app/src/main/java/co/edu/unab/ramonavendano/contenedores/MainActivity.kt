package co.edu.unab.ramonavendano.contenedores

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import co.edu.unab.ramonavendano.contenedores.ui.theme.ContenedoresTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContenedoresTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ContentScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ContentScreen(modifier: Modifier = Modifier){
    Column(
        modifier = modifier
            .background(Color.Gray)
            .fillMaxSize()
            .padding(18.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Row(
            modifier = Modifier
                .background(Color.Cyan)
                .fillMaxWidth()
                .padding(18.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Inicio",
                modifier = Modifier
                    .background(Color.Red)
                    .padding(8.dp)
            )

            Text(
                text = "Perfil",
                modifier = Modifier
                    .background(Color.Yellow)
                    .padding(8.dp)
            )

            Text(
                text = "Configuración",
                modifier = Modifier
                    .background(Color.Green)
                    .padding(8.dp)
            )
        }
        Text(text = "Encabezado")
        Text(text = "Cuerpo")
        Text(text = "Footer")
    }
}

@Preview(showSystemUi = true)
@Composable
fun PreviewContentScreen(){
    ContenedoresTheme {
        ContentScreen()
    }
}