package br.com.example.ludoboardgames.ui.components


import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

@Composable
fun AppLogo(modifier: Modifier = Modifier) {
    Text(
        "BoardGames",
        fontSize = 24.sp,
        fontStyle = FontWeight.Bold
    )
}

@Preview
@Composable
private fun AppLogoPreview() {
    AppLogo()
}