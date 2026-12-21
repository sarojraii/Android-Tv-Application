package com.cb.sarojtvapplication.ui.screens

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import androidx.tv.material3.ExperimentalTvMaterial3Api
import com.cb.sarojtvapplication.ui.components.AppButton
import com.cb.sarojtvapplication.ui.components.AppText
import com.cb.sarojtvapplication.ui.theme.AppColors
import com.cb.sarojtvapplication.ui.theme.AppDimensions
import com.cb.sarojtvapplication.ui.theme.AppTypography

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun PlayerScreen(
    channelName: String,
    streamUrl: String,
    onBack: () -> Unit
) {
    val context = LocalContext.current

    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            val mediaItem = MediaItem.fromUri(Uri.parse(streamUrl))
            setMediaItem(mediaItem)
            prepare()
            playWhenReady = true
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            exoPlayer.release()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
    ) {
        // ExoPlayer View
        AndroidView(
            factory = { ctx ->
                PlayerView(ctx).apply {
                    player = exoPlayer
                    useController = true
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        // Overlay info & Back button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppDimensions.screenPadding),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppText(
                text = "Streaming: $channelName",
                style = AppTypography.title,
                color = AppColors.TextPrimary
            )

            AppButton(
                text = "Back to Channels",
                onClick = {
                    exoPlayer.stop()
                    onBack()
                }
            )
        }
    }
}
