package com.example.trainingrythm.ui.navigation

import org.jetbrains.compose.resources.DrawableResource
import trainingrythm.shared.generated.resources.Res
import trainingrythm.shared.generated.resources.ic_import
import trainingrythm.shared.generated.resources.ic_progress
import trainingrythm.shared.generated.resources.ic_today
import trainingrythm.shared.generated.resources.ic_you

enum class Tab(
    val label: String,
    val icon: DrawableResource
) {
    TODAY(
        label = "Today",
        icon = Res.drawable.ic_today
    ),
    PROGRESS(
        label = "Progress",
        icon = Res.drawable.ic_progress
    ),
    IMPORT(
        label = "Import",
        icon = Res.drawable.ic_import
    ),
    YOU(
        label = "You",
        icon = Res.drawable.ic_you
    )
}