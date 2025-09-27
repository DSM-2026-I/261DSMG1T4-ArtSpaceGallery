package com.example.artspacegallery.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.artspacegallery.R

data class ArtPiece(
    @DrawableRes val imageResId: Int,
    @StringRes val titleResId: Int,
    @StringRes val artistResId: Int,
    @StringRes val yearResId: Int
)

object ArtPieceProvider {
    val artPieces = listOf(
        ArtPiece(
            R.drawable.artwork1,
            R.string.artwork1_title,
            R.string.artwork1_artist,
            R.string.artwork1_year
        ),
        ArtPiece(
            R.drawable.artwork2,
            R.string.artwork2_title,
            R.string.artwork2_artist,
            R.string.artwork2_year
        ),
        ArtPiece(
            R.drawable.artwork3,
            R.string.artwork3_title,
            R.string.artwork3_artist,
            R.string.artwork3_year
        ),
        ArtPiece(
            R.drawable.artwork4,
            R.string.artwork4_title,
            R.string.artwork4_artist,
            R.string.artwork4_year
        ),
    )
}
