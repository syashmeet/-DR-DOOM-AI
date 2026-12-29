
package com.doom.ai

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

class MainActivity : ComponentActivity() {

    private var tts: TextToSpeech? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale.US
            }
        }

        setContent {
            MaterialTheme {
                var redMode by androidx.compose.runtime
                    .remember { androidx.compose.runtime.mutableStateOf(true) }

                val backgroundColor =
                    if (redMode) Color(0xFF180000)
                    else Color(0xFF101820)

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(backgroundColor)
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    Text(
                        "DOOM AI",
                        color = Color.Red,
                        fontSize = 38.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        "THE SYSTEM IS ONLINE",
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(35.dp))

                    Button(
                        onClick = {
                            tts?.speak(
                                "Greetings. I am Doctor Doom. The system is online.",
                                TextToSpeech.QUEUE_FLUSH,
                                null,
                                "doom"
                            )
                        },
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("ACTIVATE DOOM")
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    OutlinedButton(
                        onClick = { redMode = !redMode }
                    ) {
                        Text("CHANGE SYSTEM MODE")
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        tts?.shutdown()
        super.onDestroy()
    }
}
