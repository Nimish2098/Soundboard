package com.example.soundboard.ui.components

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.soundboard.SampleData
import com.example.soundboard.model.Message
import com.example.soundboard.ui.theme.SoundboardTheme

@Composable
fun Conversation(messages: List<Message>){
    LazyColumn() {
        items(messages){
                message-> MessageCard(message)
        }
    }
}

