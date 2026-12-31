
package com.maymun.ai

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.speech.RecognizerIntent
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            JarvisScreen()
        }
    }
}

@Composable
fun JarvisScreen() {
    val context = androidx.compose.ui.platform.LocalContext.current

    var message by remember {
        mutableStateOf("Hello! আমি Jarvis AI")
    }

    var listening by remember {
        mutableStateOf(false)
    }

    fun runCommand(command: String) {
        val text = command.lowercase()
        listening = false

        when {
            text.contains("youtube") ||
            text.contains("ইউটিউব") -> {
                context.startActivity(
                    Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://youtube.com")
                    )
                )
                message = "YouTube খুলছি"
            }

            text.contains("whatsapp") ||
            text.contains("হোয়াটসঅ্যাপ") ||
            text.contains("হোয়াটসঅ্যাপ") -> {
                val app = context.packageManager
                    .getLaunchIntentForPackage("com.whatsapp")

                if (app != null) {
                    context.startActivity(app)
                    message = "WhatsApp খুলছি"
                } else {
                    message = "WhatsApp ইনস্টল নেই"
                }
            }

            text.contains("wifi") ||
            text.contains("ওয়াইফাই") ||
            text.contains("ওয়াইফাই") -> {
                context.startActivity(
                    Intent(Settings.ACTION_WIFI_SETTINGS)
                )
                message = "Wi-Fi সেটিংস খুলছি"
            }

            text.contains("call") ||
            text.contains("কল") -> {
                context.startActivity(
                    Intent(Intent.ACTION_DIAL)
                )
                message = "কল করার জন্য ডায়ালার খুলছি"
            }

            else -> {
                message = "তুমি বলেছ: $command"
            }
        }
    }

    val speechLauncher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            listening = false

            if (result.resultCode == Activity.RESULT_OK) {
                val words = result.data?.getStringArrayListExtra(
                    RecognizerIntent.EXTRA_RESULTS
                )

                if (!words.isNullOrEmpty()) {
                    runCommand(words[0])
                }
            }
        }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->
            if (granted) {
                val intent = Intent(
                    RecognizerIntent.ACTION_RECOGNIZE_SPEECH
                ).apply {
                    putExtra(
                        RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                        RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
                    )
                    putExtra(
                        RecognizerIntent.EXTRA_LANGUAGE,
                        "bn-BD"
                    )
                    putExtra(
                        RecognizerIntent.EXTRA_PROMPT,
                        "বলুন, আমি শুনছি..."
                    )
                }

                listening = true
                speechLauncher.launch(intent)
            } else {
                message = "Microphone permission প্রয়োজন"
            }
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF080808))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "MAYMUN AI",
            color = Color(0xFFFFD700),
            fontSize = 30.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "JARVIS VOICE ASSISTANT",
            color = Color.White,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(55.dp))

        Button(
            onClick = {
                permissionLauncher.launch(
                    Manifest.permission.RECORD_AUDIO
                )
            },
            modifier = Modifier.size(150.dp),
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFFD700)
            )
        ) {
            Text(
                text = "🎤",
                fontSize = 55.sp
            )
        }

        Spacer(modifier = Modifier.height(35.dp))

        Text(
            text = if (listening) "শুনছি..." else "মাইক্রোফোন চাপ দিয়ে কথা বলো",
            color = Color(0xFFFFD700),
            fontSize = 17.sp
        )

        Spacer(modifier = Modifier.height(25.dp))

        Surface(
            color = Color(0xFF1B1B1B),
            shape = RoundedCornerShape(15.dp)
        ) {
            Text(
                text = message,
                color = Color.White,
                modifier = Modifier.padding(20.dp),
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(35.dp))

        Text(
            text = "বাংলায় বলুন: YouTube খোলো",
            color = Color.LightGray,
            fontSize = 14.sp
        )
    }
}
