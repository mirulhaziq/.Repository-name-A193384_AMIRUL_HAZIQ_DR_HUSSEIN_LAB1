// The package name is kept as is, per your request.
package com.example.a193384_amirul_haziq_dr_hussein_lab1

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a193384_amirul_haziq_dr_hussein_lab1.ui.theme.A193384_AMIRUL_HAZIQ_DR_HUSSEINLAB1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            A193384_AMIRUL_HAZIQ_DR_HUSSEINLAB1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    WeddingCardScreen()
                }
            }
        }
    }
}

@Composable
fun WeddingCardScreen() {
    // State is "hoisted" here so both portrait and landscape layouts can share it.
    var userMessage by remember { mutableStateOf("") }

    // This Box with the background image is common to both layouts.
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.weddingcardbackground),
            contentDescription = "Wedding background with flowers",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // STEP 1: Detect the current screen configuration.
        val configuration = LocalConfiguration.current

        // STEP 2: Use a 'when' statement to choose the layout based on orientation.
        when (configuration.orientation) {
            Configuration.ORIENTATION_LANDSCAPE -> {
                // If the screen is horizontal, show the landscape layout.
                LandscapeLayout(
                    userMessage = userMessage,
                    onMessageChange = { userMessage = it }
                )
            }
            else -> {
                // Otherwise, default to the portrait layout.
                PortraitLayout(
                    userMessage = userMessage,
                    onMessageChange = { userMessage = it }
                )
            }
        }
    }
}

// STEP 3: The original layout is moved into its own composable for portrait mode.
@Composable
fun PortraitLayout(userMessage: String, onMessageChange: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        InvitationText()
        Spacer(modifier = Modifier.height(40.dp))
        RsvpSection(
            userMessage = userMessage,
            onMessageChange = onMessageChange
        )
    }
}

// STEP 4: A new layout is created for landscape mode using a Row.
@Composable
fun LandscapeLayout(userMessage: String, onMessageChange: (String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalArrangement = Arrangement.SpaceAround, // Pushes content apart
        verticalAlignment = Alignment.CenterVertically
    ) {
        // The Row is split into two weighted columns. Each takes up half the space.
        Column(
            modifier = Modifier.weight(1f), // Takes up 50% of the width
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            InvitationText()
        }
        Column(
            modifier = Modifier.weight(1f), // Takes up the other 50%
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            RsvpSection(
                userMessage = userMessage,
                onMessageChange = onMessageChange
            )
        }
    }
}

// To avoid duplicating code, the text and RSVP sections are extracted.
@Composable
fun InvitationText() {
    Text(
        text = "You are invited to the wedding of",
        fontSize = 18.sp,
        fontFamily = FontFamily.Serif,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(16.dp))
    Text(
        text = "Alex & Jamie",
        fontSize = 42.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Cursive,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(24.dp))
    Text(
        text = "Saturday, 26 October 2026",
        fontSize = 20.sp,
        fontFamily = FontFamily.Serif,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(8.dp))
    Text(
        text = "The Grand Garden Hall",
        fontSize = 18.sp,
        fontFamily = FontFamily.SansSerif,
        textAlign = TextAlign.Center,
        color = Color.DarkGray
    )
}

@Composable
fun RsvpSection(userMessage: String, onMessageChange: (String) -> Unit) {
    OutlinedTextField(
        value = userMessage,
        onValueChange = onMessageChange,
        label = { Text("Enter your message or RSVP") },
        modifier = Modifier.fillMaxWidth()
    )
    Spacer(modifier = Modifier.height(24.dp))
    Button(
        onClick = { /* Handle button click action here */ },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
    ) {
        Text(text = "RSVP", fontSize = 18.sp)
    }
}


// --- Previews ---

@Preview(showBackground = true, name = "Portrait Preview")
@Composable
fun WeddingCardPortraitPreview() {
    A193384_AMIRUL_HAZIQ_DR_HUSSEINLAB1Theme {
        // We now preview the main screen, which handles orientation.
        WeddingCardScreen()
    }
}

// You can add a special preview just for your landscape layout.
@Preview(showBackground = true, name = "Landscape Preview",
    widthDp = 800, heightDp = 360) // Simulate a landscape device
@Composable
fun WeddingCardLandscapePreview() {
    A193384_AMIRUL_HAZIQ_DR_HUSSEINLAB1Theme {
        LandscapeLayout(userMessage = "", onMessageChange = {})
    }
}