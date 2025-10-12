package com.example.kartunama23_051dan063

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kartunama23_051dan063.R
import com.example.kartunama23_051dan063.ui.theme.KartuNama23_051dan063Theme

val BgColor = Color(0xFFD0E0D7)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KartuNama23_051dan063Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = BgColor
                ) {
                    Card()
                }
            }
        }
    }
}

@Composable
fun Card() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(1.dp))

        ProfileSection(
            fullName = "Benediktus Fladio",
            title = "Android Developer Extraordinaire"
        )

        ContactSection(
            telp = "0812-3456-7890",
            socialHandle = "@AndroidDev",
            email = "benediktu@gmail.com"
        )
    }
}

@Composable
fun ProfileSection(fullName: String, title: String) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo_android),
            contentDescription = "Logo Android",
            modifier = Modifier
                .size(98.dp)
                .background(Color(0xFF073042))
                .padding(16.dp)
        )

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = fullName,
            fontSize = 28.sp,
            fontWeight = FontWeight.Light,
            color = Color.Black
        )

        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E8144)
        )
    }
}

@Composable
fun ContactSection(telp: String, socialHandle: String, email: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ContactRow(icon = Icons.Default.Call, text = telp)
        Spacer(modifier = Modifier.height(8.dp))
        ContactRow(icon = Icons.Default.Share, text = socialHandle)
        Spacer(modifier = Modifier.height(8.dp))
        ContactRow(icon = Icons.Default.Email, text = email)
    }
}

@Composable
fun ContactRow(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.padding(vertical = 4.dp)
    ) {
        val descrip = when (icon) {
            Icons.Default.Call -> "Telephone Number"
            Icons.Default.Share -> "Social Handle"
            Icons.Default.Email -> "Email"
            else -> null
        }

        Icon(
            imageVector = icon,
            contentDescription = descrip,
            tint = Color(0xFF1E8148),
            modifier = Modifier.size(20.dp)
        )

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = text,
            fontSize = 16.sp,
            color = Color.Black
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CardPreview() {
    KartuNama23_051dan063Theme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = BgColor
        ) {
            Card()
        }
    }
}
