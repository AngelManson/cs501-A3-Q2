package com.example.individualassignment3_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Badge
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.example.individualassignment3_2.ui.theme.IndividualAssignment32Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IndividualAssignment32Theme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = {
                        @OptIn(ExperimentalMaterial3Api::class)
                        CenterAlignedTopAppBar(
                            title = { Text("Profile Screen", fontWeight = FontWeight.Bold) }
                        )
                    }
                ) { innerPadding ->
                    ProfileHeader(modifier = Modifier.padding(innerPadding)
//                        .fillMaxSize()
                    )

                }
            }
        }
    }
}

@Composable
fun ProfileHeader(modifier: Modifier = Modifier){
    //do I need an outer box?
    Box(modifier = Modifier
        .fillMaxWidth()
        .aspectRatio(1.5f)
    ){
        Box(modifier = modifier //header
            .fillMaxWidth()
//            .size(300.dp)
            .height(280.dp)
    //        .aspectRatio(1.5f) //or 2
            .background(Color(0xFFF8BBD0))
        )

        Box(modifier = Modifier //avatar
            .align(Alignment.TopCenter)
            .size(170.dp)
//            .offset(y=30.dp, x=10.dp)
            .offset(y=120.dp)
            .clip(CircleShape)
            .zIndex(2f) //what is this?
            .background(Color(0x94E91E63)),
            contentAlignment = Alignment.Center
        ){
            Icon(imageVector = Icons.Default.AccountCircle,
                contentDescription = "Profile Picture",
                modifier = Modifier.size(160.dp),
                tint = Color(0xFFFCE4EC)
            )
        }

        Card(modifier = Modifier //overlapping card
//            .fillMaxWidth()
//            .size(width=260.dp, height=230.dp)
            .align(Alignment.TopCenter)
            .offset(y=220.dp)
            .zIndex(1f)
            .fillMaxWidth(),
//            .background(Color.Transparent)
//            .padding(end=10.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFF69DBB)
            ),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding( top = 40.dp)
                    .fillMaxSize(),
//                .background(Color.Transparent),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Angel Manson",
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Graduating May 2026",
                )
                Text(
                    text = "Computer Science Major",
                )
                Text(
                    text = "Business Minor",
                )

                Spacer(modifier = Modifier.height(6.dp))

                Badge { Text("Verified Student") }

                Spacer(modifier = Modifier.height(5.dp))

                AssistChip(
                    onClick = { },
                    label = { Text("Edit Profile") },
                )

            }

        }
    }

}


@Preview(showBackground = true)
@Composable
fun ProfileHeaderPreview() {
    IndividualAssignment32Theme {
        Scaffold(modifier = Modifier.fillMaxSize(),
            topBar = {
                @OptIn(ExperimentalMaterial3Api::class)
                CenterAlignedTopAppBar(
                    title = { Text("Profile Screen", fontWeight = FontWeight.Bold) }
                )
            }
        ) { innerPadding ->
            ProfileHeader(modifier = Modifier.padding(innerPadding)
//                        .fillMaxSize()
            )
            //do I need an outer box?
//            Box(modifier = Modifier //header
//                .padding(innerPadding)
//                .fillMaxWidth()
//                .aspectRatio(1.5f) //or 2
//                .background(Color(0xFFE91E63))){
//
//            }
//
//            Box(modifier = Modifier //Profile
//            ){
//
//            }
//            Box(modifier = Modifier //header
//                .padding(innerPadding)
//                .fillMaxWidth()
//                .aspectRatio(1.5f) //or 2
//                .background(Color(0xFFE91E63))){
//
//                Box(modifier = Modifier //avatar
//                    .align(Alignment.TopStart)
//                    .size(200.dp)
//                    .offset(y=80.dp)
//                    .clip(CircleShape)
//                    .background(Color.LightGray),
//                    contentAlignment = Alignment.Center
//                ){
//
//                }
//
//            }
//
//            Card(modifier = Modifier //overlapping card
//            ){
//
//            }

        }
    }
}