package com.kishorramani.navigation3.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.kishorramani.navigation3.navigation.ResultStore

@Composable
fun SettingScreen(
    resultStore: ResultStore,
    onChangeSettingClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val setting = resultStore.getResult<String>("main_setting")
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = onChangeSettingClick
        ) {
            Text("Current Setting: ${setting ?: "Default"}")
        }
    }
}
