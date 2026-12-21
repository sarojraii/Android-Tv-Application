package com.cb.sarojtvapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.tv.material3.ExperimentalTvMaterial3Api
import com.cb.sarojtvapplication.ui.components.AppButton
import com.cb.sarojtvapplication.ui.components.AppText
import com.cb.sarojtvapplication.ui.theme.AppColors
import com.cb.sarojtvapplication.ui.theme.AppDimensions
import com.cb.sarojtvapplication.ui.theme.AppTypography

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun DetailScreen(
    movieTitle: String,
    onBack: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
            .padding(AppDimensions.screenPadding),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AppText(
                text = movieTitle,
                style = AppTypography.heroTitle,
                color = AppColors.TextPrimary
            )

            Spacer(modifier = Modifier.height(AppDimensions.spacingMD))

            AppText(
                text = "Detailed overview, cast, and description for $movieTitle.",
                style = AppTypography.body,
                color = AppColors.TextSecondary
            )

            Spacer(modifier = Modifier.height(AppDimensions.spacingXL))

            Row(
                horizontalArrangement = Arrangement.spacedBy(AppDimensions.spacingMD)
            ) {
                AppButton(
                    text = "Play Movie",
                    onClick = { /* Handle play action */ }
                )

                AppButton(
                    text = "Go Back",
                    onClick = onBack
                )
            }
        }
    }
}
