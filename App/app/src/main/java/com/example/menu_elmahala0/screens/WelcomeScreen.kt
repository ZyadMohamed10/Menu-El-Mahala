package com.example.menu_elmahala0.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.menu_elmahala0.R
import com.example.menu_elmahala0.ui.theme.NavyText
import com.example.menu_elmahala0.ui.theme.SkyBluePrimary

@Composable
fun WelcomeScreen(onStartClick: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize()) {

        // لباك جروند
        Image(
            painter = painterResource(id = R.drawable.welcomescreen),
            contentDescription = "صورة المحلة الكبرى",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )


        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp)
                .padding(top = 90.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // اللوجو وجمله الترحيب
            Image(
                painter = painterResource(id = R.drawable.icon),
                contentDescription = "شعار منيو المحلة",
                modifier = Modifier.size(90.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "أهلاً بك في",
                fontSize = 20.sp,
                color = NavyText
            )

            Text(
                text = "منيو المحلة",
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                color = NavyText
            )

            Spacer(modifier = Modifier.height(28.dp))

            // زرار البدايه
            Button(
                onClick = { onStartClick() },
                colors = ButtonDefaults.buttonColors(containerColor = SkyBluePrimary),
                shape = CircleShape,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "ابدأ",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = NavyText
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = NavyText
                    )
                }
            }
        }
    }
}