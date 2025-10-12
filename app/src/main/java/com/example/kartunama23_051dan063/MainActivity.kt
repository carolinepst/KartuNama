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

//program sudah di test 051
// Variabel BgColor/Background Color agar dapat langsung diakses di luar MainActivity
val BgColor = Color(0xFFD0E0D7)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Composable otomatis untuk memastikan tampilan yang konsisten
            KartuNama23_051dan063Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    //warna latar belakang atau Background Color
                    color = BgColor
                ) {
                    // Composable yang berisi seluruh konten kartu nama
                    Card()
                }
            }
        }
    }
}

@Composable
fun Card() {
    // Column/kolom keseluruhan untuk menampung seluruh konten profil dan kontak
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        // di bawah ini untuk memisahkan antara konten profl & kontak
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Spacer agar konten ke tengah/bawah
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

// FUNGSI AREA PROFIL
@Composable
fun ProfileSection(fullName: String, title: String) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Pegnaturan Logo Android
        Image(
            // menggunakan logo yg telah di input lewat Resource Manager
            painter = painterResource(id = R.drawable.logo_android),

            // Penggunaan COntent Description
            contentDescription = "Logo Android",
            modifier = Modifier
                .size(98.dp)

                // Warna box untuk backgroudn logo Android
                .background(Color(0xFF073042))
                .padding(16.dp)
        )
        // Spacer untuk jarak
        Spacer(modifier = Modifier.height(18.dp))

        // Pengaturan Nama Lengkap
        Text(
            text = fullName,
            fontSize = 28.sp,
            fontWeight = FontWeight.Light,
            color = Color.Black
        )

        // Pengaturan Jabatan/Title dari pekerja
        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E8144)
        )
    }
}

// FUNGSI KONTAK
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

// FUNGSI UNTUK BARIS KONTAK
@Composable
fun ContactRow(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {
    Row(

        // parameter horizontalArrangement
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.padding(vertical = 4.dp)
    ) {
        // Kebutuhan Penggunaan COntent Description
        val descrip = when (icon) {
            Icons.Default.Call -> "Telephone Number"
            Icons.Default.Share -> "Social Handle"
            Icons.Default.Email -> "Email"
            else -> null
        }

        // Pengaturan Ikon
        Icon(
            imageVector = icon,
            // Penggunaan COntent Description
            contentDescription = descrip,
            tint = Color(0xFF1E8148),
            modifier = Modifier.size(20.dp)
        )

        // Spacer untuk jarak antara ikon dan teks
        Spacer(modifier = Modifier.width(8.dp))

        // Teks Kontak
        Text(
            text = text,
            fontSize = 16.sp,
            color = Color.Black
        )
    }
}

// FUNGSI PREVIEW TAMPILAN KARTU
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
// Program sudah di test ( 235314063 - Caroline Alina Pasti )


