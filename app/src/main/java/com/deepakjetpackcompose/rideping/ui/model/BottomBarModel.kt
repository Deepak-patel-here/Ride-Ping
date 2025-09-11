package com.deepakjetpackcompose.rideping.ui.model

import androidx.compose.ui.graphics.vector.ImageVector

data class BottomBarModel(
    val title:String,
    val icon: ImageVector,
    val onClick:()->Unit,
)
