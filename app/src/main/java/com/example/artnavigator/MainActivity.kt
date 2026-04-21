package com.example.artnavigator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtSpaceApp()
        }
    }
}

@Composable
fun ArtSpaceApp() {

    var currentArtwork by remember { mutableStateOf(1) }

    val artworkImage = when (currentArtwork) {
        1 -> R.drawable.art1
        2 -> R.drawable.art2
        else -> R.drawable.art3
    }

    val artworkTitle = when (currentArtwork) {
        1 -> "Starry Night"
        2 -> "Mona Lisa"
        else -> "The Scream"
    }

    val artistYear = when (currentArtwork) {
        1 -> "Vincent van Gogh (1889)"
        2 -> "Leonardo da Vinci (1503)"
        else -> "Edvard Munch (1893)"
    }

    val configuration = LocalConfiguration.current
    val screenWidth = configuration.screenWidthDp

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {

        if (screenWidth < 600) {
            // 📱 Phone Layout
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceEvenly
            ) {

                ArtworkSection(artworkImage, artworkTitle, artistYear)

                NavigationButtons(
                    onPrevious = {
                        currentArtwork =
                            if (currentArtwork == 1) 3 else currentArtwork - 1
                    },
                    onNext = {
                        currentArtwork =
                            if (currentArtwork == 3) 1 else currentArtwork + 1
                    }
                )
            }
        } else {
            // 💻 Tablet Layout
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                ArtworkSection(
                    artworkImage,
                    artworkTitle,
                    artistYear,
                    modifier = Modifier.weight(1f)
                )

                NavigationButtons(
                    modifier = Modifier.weight(1f),
                    onPrevious = {
                        currentArtwork =
                            if (currentArtwork == 1) 3 else currentArtwork - 1
                    },
                    onNext = {
                        currentArtwork =
                            if (currentArtwork == 3) 1 else currentArtwork + 1
                    }
                )
            }
        }
    }
}

@Composable
fun ArtworkSection(
    imageRes: Int,
    title: String,
    artist: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = title,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center
        )

        Text(
            text = artist,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun NavigationButtons(
    modifier: Modifier = Modifier,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Button(onClick = onPrevious) {
            Text("Previous")
        }
        Button(onClick = onNext) {
            Text("Next")
        }
    }
}