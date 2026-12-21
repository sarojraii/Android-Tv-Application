package com.cb.sarojtvapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.tv.material3.ExperimentalTvMaterial3Api
import com.cb.sarojtvapplication.ui.components.AppButton
import com.cb.sarojtvapplication.ui.components.AppCard
import com.cb.sarojtvapplication.ui.components.AppText
import com.cb.sarojtvapplication.ui.theme.AppColors
import com.cb.sarojtvapplication.ui.theme.AppDimensions
import com.cb.sarojtvapplication.ui.theme.AppTypography

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun HomeScreen(
    onMovieClick: (String) -> Unit = {},
    onLiveTvClick: () -> Unit = {}
) {
    val trendingMovies = listOf(
        "Action Movie 1",
        "Sci-Fi Adventure",
        "Drama Series",
        "Comedy Special",
        "Thriller Ep. 1",
        "Documentary HD"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
            .padding(AppDimensions.screenPadding)
    ) {
        // App / Screen Title & Live TV Navigation Button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppText(
                text = "Saroj TV Home",
                style = AppTypography.screenTitle,
                color = AppColors.TextPrimary
            )
            AppButton(
                text = "Browse Live TV",
                onClick = onLiveTvClick
            )
        }

        Spacer(modifier = Modifier.height(AppDimensions.spacingLG))

        // Hero Banner Section
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .background(AppColors.Surface)
                .padding(AppDimensions.spacingLG),
            contentAlignment = Alignment.BottomStart
        ) {
            Column {
                AppText(
                    text = "Featured Live & Movies",
                    style = AppTypography.heroTitle,
                    color = AppColors.TextPrimary
                )
                Spacer(modifier = Modifier.height(AppDimensions.spacingXS))
                AppText(
                    text = "Stream the best entertainment instantly on your TV.",
                    style = AppTypography.body,
                    color = AppColors.TextSecondary
                )
                Spacer(modifier = Modifier.height(AppDimensions.spacingMD))
                AppButton(
                    text = "Watch Now",
                    onClick = { onMovieClick("Featured Item") }
                )
            }
        }

        Spacer(modifier = Modifier.height(AppDimensions.spacingXL))

        // Trending Section Title
        AppText(
            text = "Trending Now",
            style = AppTypography.title,
            color = AppColors.TextPrimary
        )

        Spacer(modifier = Modifier.height(AppDimensions.spacingMD))

        // Horizontal Row of TV Cards (LazyRow for D-pad horizontal scrolling)
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(AppDimensions.spacingMD),
            contentPadding = PaddingValues(horizontal = 4.dp)
        ) {
            items(trendingMovies) { movieTitle ->
                AppCard(
                    modifier = Modifier
                        .width(AppDimensions.movieCardWidth)
                        .height(AppDimensions.movieCardHeight),
                    onClick = { onMovieClick(movieTitle) }
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        AppText(
                            text = movieTitle,
                            style = AppTypography.title,
                            color = AppColors.TextPrimary
                        )
                    }
                }
            }
        }
    }
}
