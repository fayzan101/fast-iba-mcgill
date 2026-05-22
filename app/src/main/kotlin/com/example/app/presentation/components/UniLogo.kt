package com.example.app.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.app.presentation.theme.UniGold
import com.example.app.presentation.theme.UniNavy

@Composable
fun UniLogo(
    modifier: Modifier = Modifier,
    size: Dp = 72.dp,
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(20.dp))
            .background(UniNavy),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = Icons.Default.School,
            contentDescription = null,
            tint = UniGold,
            modifier = Modifier.size(size * 0.55f),
        )
    }
}
