package cat.itb.lamevaprimeraapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import cat.itb.lamevaprimeraapp.resources.Res
import cat.itb.lamevaprimeraapp.resources.estrella
import org.jetbrains.compose.resources.painterResource
import androidx.compose.ui.tooling.preview.Preview

/**
 * Composable arrel de l'app. És el mateix per a Android, escriptori i web.
 */
@Composable
@Preview
fun App() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterVertically),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Salutacio()
                Estrella()
                CaixaBlava()
            }
        }
    }
}

/** 1. Un text amb el Hello World. */
@Composable
fun Salutacio() {
    Text(
        text = "Hello World!",
        style = MaterialTheme.typography.headlineMedium,
    )
}

/** 2. Una imatge carregada des de composeResources/drawable. */
@Composable
fun Estrella() {
    Image(
        painter = painterResource(Res.drawable.estrella),
        contentDescription = "Una estrella",
        modifier = Modifier.size(120.dp),
    )
}

/** 3. Una caixa de color blau. */
@Composable
fun CaixaBlava() {
    Box(
        modifier = Modifier
            .size(120.dp)
            .background(Color.Blue),
    )
}
