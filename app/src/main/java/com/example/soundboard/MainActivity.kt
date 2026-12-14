package com.example.soundboard

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.soundboard.model.Message
import com.example.soundboard.ui.components.Conversation
import com.example.soundboard.ui.components.MessageCard
import com.example.soundboard.ui.components.MessageTopBar
import com.example.soundboard.ui.theme.SoundboardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SoundboardTheme() {
                MessageTopBar()
                Conversation(SampleData.conversationSample)
            }
        }
    }
}



@Preview(name = "Light Mode")
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    name = "Dark Mode"
)
@Composable
fun PreviewMessageCard(){
    SoundboardTheme() {
        Surface() {
            MessageCard(Message("Lexi","What you doing I am good"))
        }
    }
}
@Preview
@Composable()
fun PreviewConversation(){
    SoundboardTheme() {
        Conversation(SampleData.conversationSample)
    }
}