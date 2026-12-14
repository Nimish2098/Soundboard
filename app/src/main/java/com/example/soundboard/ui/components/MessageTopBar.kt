package com.example.soundboard.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.soundboard.R
import com.example.soundboard.model.Title
import com.example.soundboard.ui.theme.SoundboardTheme


@Composable
fun MessageTopBar(title: Title){
    SoundboardTheme() {
        Row() {
            Image(
                painter = painterResource(R.drawable._20260921_233546),
                contentDescription = "Friend",
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .border(1.dp, MaterialTheme.colorScheme.primary,CircleShape)
            )
            Column(){
                Text(
                    text = title.name,
                    color = MaterialTheme.colorScheme.secondary,
                    style = MaterialTheme.typography.titleMedium

                )
                Text(text = title.contact)

            }
        }
    }
}

@Preview
@Composable
fun PreviewMessageTopBar(){
    MessageTopBar(Title("Friend","93021xxxx"))
}