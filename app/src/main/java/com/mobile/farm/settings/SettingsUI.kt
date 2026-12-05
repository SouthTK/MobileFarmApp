package com.mobile.farm.settings

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(
    onCityChange: () -> Unit,
    onNavigateBack: () -> Unit
) {
    Text ("Current Settings")
    Text ("Current location: _______")

    Button(
        onClick = onCityChange, // change current location, longitude and latitude in some persistent data
        shape = RoundedCornerShape(4.dp),
        modifier = Modifier.padding(10.dp).width(160.dp)
    ) {
        Text("Change Location")
    }

    Button(
        onClick = onNavigateBack,
        shape = RoundedCornerShape(4.dp),
        modifier = Modifier.padding(10.dp).width(160.dp)
    ) {
        Text("Back")
    }
}