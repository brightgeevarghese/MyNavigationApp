package com.bright.mynavigationapp.feature.setting

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.bright.mynavigationapp.data.Setting

@Composable
fun SettingScreen(modifier: Modifier = Modifier) {
    Column {
        Setting.entries.toList().forEach {setting: Setting->
            Text(text = setting.name)
        }
    }
}