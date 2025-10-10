package com.example.kartunama23_051dan063
import androidx.compose.ui.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.kartunama23_051dan063.ui.theme.KartuNama23_051dan063Theme
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KartuNama23_051dan063Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFD0E0D7)
                ) {
                    BusinessCard()
                }
            }
        }
    }
}

@Composable
fun BusinessCard() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Profile()
        Spacer(modifier = Modifier.height(16.dp))
        ContactSection()
    }
}




@Composable
fun Profile() {
        Text(
            text = "Benediktus Fladio",
            fontSize = 32.sp

        )

    Text(
        text = "Android Developer Extraordinaire",
        fontSize = 18.sp

    )

}

@Composable
fun ContactSection() {
    Column {
        Text(text = "📞 0812-3456-7890", fontSize = 18.sp)
        Text("📤 @benedikflo", fontSize = 18.sp)
        Text(text = "✉️ benediktu@gmail.com", fontSize = 18.sp)
    }
}




@Preview(showBackground = true)
@Composable
fun BusinessCardPreview() {
    KartuNama23_051dan063Theme {
        BusinessCard()
    }
}