package com.example.my30daysapp.data

import com.example.my30daysapp.R
import com.example.my30daysapp.model.Tip

object TipsRepository {
    val tips = listOf(
        Tip(1, "Faites une courte marche dehors pour respirer l’air frais.", R.drawable.day1),
        Tip(2, "Écoutez un nouveau podcast ou un livre audio.", R.drawable.day2),
        Tip(3, "Buvez un grand verre d’eau dès le matin.", R.drawable.day3),
        Tip(4, "Prenez cinq minutes pour méditer ou respirer profondément.", R.drawable.day4),
        Tip(5, "Écrivez trois choses pour lesquelles vous êtes reconnaissant(e).", R.drawable.day5),
        // ... Ajoute jusqu’à 30 jours
    )
}
