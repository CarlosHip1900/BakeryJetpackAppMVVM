package dev.carlos.mobile.bakery.view.screen

fun categoryEmoji(category: String): String = when (category) {
    "Pães"                  -> "🍞"
    "Bolos"                 -> "🎂"
    "Doces"                 -> "🍬"
    "Salgados"              -> "🥐"
    "Laticínios"            -> "🧀"
    "Frios e Embutidos"     -> "🥩"
    "Bebidas"               -> "🥤"
    "Frutas e Verduras"     -> "🥦"
    "Grãos e Cereais"       -> "🌾"
    "Temperos e Condimentos"-> "🧂"
    "Ovos e Derivados"      -> "🥚"
    "Outros"                -> "📦"
    else                    -> "🛒"
}