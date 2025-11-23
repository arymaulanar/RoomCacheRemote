package com.paopeye.roomcacheremote.ui.theme.util

import androidx.compose.ui.graphics.Color
import com.paopeye.roomcacheremote.ui.theme.*

fun getTypeColor(type: String): Color {
    return when (type.lowercase()) {
        "fire" -> Fire
        "water" -> Water
        "electric" -> Electric
        "grass" -> Grass
        "ice" -> Ice
        "fighting" -> Fighting
        "poison" -> Poison
        "ground" -> Ground
        "flying" -> Flying
        "psychic" -> Psychic
        "bug" -> Bug
        "rock" -> Rock
        "ghost" -> Ghost
        "dragon" -> Dragon
        "steel" -> Steel
        "fairy" -> Fairy
        "normal" -> Normal
        else -> Normal
    }
}
