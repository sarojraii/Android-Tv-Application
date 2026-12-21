package com.cb.sarojtvapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.tv.material3.ExperimentalTvMaterial3Api
import com.cb.sarojtvapplication.data.DummyLiveApi
import com.cb.sarojtvapplication.data.LiveChannel
import com.cb.sarojtvapplication.ui.components.AppCard
import com.cb.sarojtvapplication.ui.components.AppText
import com.cb.sarojtvapplication.ui.theme.AppColors
import com.cb.sarojtvapplication.ui.theme.AppDimensions
import com.cb.sarojtvapplication.ui.theme.AppTypography

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun LiveScreen(
    onChannelClick: (LiveChannel) -> Unit
) {
    val channels = remember { DummyLiveApi.getChannels() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
            .padding(AppDimensions.screenPadding)
    ) {
        AppText(
            text = "Live TV Channels",
            style = AppTypography.screenTitle,
            color = AppColors.TextPrimary
        )

        Spacer(modifier = Modifier.height(AppDimensions.spacingLG))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(AppDimensions.spacingMD)
        ) {
            items(channels) { channel ->
                AppCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    onClick = { onChannelClick(channel) }
                ) {
                    Row(
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            AppText(
                                text = channel.name,
                                style = AppTypography.title,
                                color = AppColors.TextPrimary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            AppText(
                                text = "Now Playing: ${channel.currentProgram}",
                                style = AppTypography.body,
                                color = AppColors.TextSecondary
                            )
                        }
                        AppText(
                            text = channel.category,
                            style = AppTypography.caption,
                            color = AppColors.Secondary
                        )
                    }
                }
            }
        }
    }
}
