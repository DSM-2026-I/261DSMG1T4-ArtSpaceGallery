package com.example.artspacegallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspacegallery.data.ArtPiece
import com.example.artspacegallery.data.ArtPieceProvider
import com.example.artspacegallery.ui.theme.ArtSpaceGalleryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtSpaceGalleryTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ArtSpaceGalleryApp()
                }
            }
        }
    }
}

@Composable
fun ArtSpaceGalleryApp(modifier: Modifier = Modifier) {
    var currentArtPieceIndex by remember { mutableStateOf(0) }
    val artPieces = ArtPieceProvider.artPieces
    val currentArtPiece = artPieces[currentArtPieceIndex]

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Imagen de la obra de arte
        ArtworkDisplay(
            artPiece = currentArtPiece,
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Descripción de la obra de arte
        ArtworkDescriptor(artPiece = currentArtPiece)

        Spacer(modifier = Modifier.height(32.dp))

        // Botones de navegación
        NavigationControls(
            onPreviousClick = {
                currentArtPieceIndex = (currentArtPieceIndex - 1 + artPieces.size) % artPieces.size
            },
            onNextClick = {
                currentArtPieceIndex = (currentArtPieceIndex + 1) % artPieces.size
            },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun ArtworkDisplay(artPiece: ArtPiece, modifier: Modifier = Modifier) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
            .shadow(elevation = 4.dp) // Sombra suave para la imagen
    ) {
        Image(
            painter = painterResource(id = artPiece.imageResId),
            contentDescription = stringResource(id = artPiece.titleResId),
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(),
            contentScale = ContentScale.Fit // Escala la imagen para llenar el espacio
        )
    }
}

@Composable
fun ArtworkDescriptor(artPiece: ArtPiece, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = stringResource(id = artPiece.titleResId),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row {
                Text(
                    text = stringResource(id = artPiece.artistResId),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = " (${stringResource(id = artPiece.yearResId)})",
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun NavigationControls(
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround, // Distribuye los botones equitativamente
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = onPreviousClick,
            modifier = Modifier.weight(1f)
        ) {
            Text(text = stringResource(R.string.previous_button))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Button(
            onClick = onNextClick,
            modifier = Modifier.weight(1f)
        ) {
            Text(text = stringResource(R.string.next_button))
        }
    }
}

@Preview(showBackground = true, device = "id:pixel_tablet")
@Composable
fun ArtSpaceAppPreview() {
    ArtSpaceGalleryTheme {
        ArtSpaceGalleryApp()
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpaceAppPreview2() {
    ArtSpaceGalleryTheme {
        ArtSpaceGalleryApp()
    }
}