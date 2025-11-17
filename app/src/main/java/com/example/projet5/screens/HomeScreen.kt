package com.example.my30daysapp.ui.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.example.my30daysapp.data.TipsRepository
import com.example.my30daysapp.ui.components.DayCard

@Composable
fun HomeScreen() {
    LazyColumn {
        items(TipsRepository.tips) { tip ->
            DayCard(tip)
        }
    }
}
