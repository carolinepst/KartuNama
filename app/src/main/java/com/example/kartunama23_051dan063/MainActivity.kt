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


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KartuNama23_051dan063Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    BusinessCard()
                }
            }
        }
    }
}

@Composable
fun BusinessCard() {
  }

@Composable
fun Profile() {
        Text(
            text = "Full Name",
            fontSize = 32.sp

        )

}

@Composable
fun ContactSection() {

}



@Preview(showBackground = true)
@Composable
fun BusinessCardPreview() {
    KartuNama23_051dan063Theme {
        BusinessCard()
    }
}