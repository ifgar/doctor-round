package net.iessochoa.sergiocontreras.doctorround.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import net.iessochoa.sergiocontreras.doctorround.ui.theme.Typography

/**
 * Project: DoctorRound
 * From: net.iessochoa.sergiocontreras.doctorround.ui.components
 * Created by: Contr
 * On: 22/11/2025 at 20:43
 * Creado en Settings -> Editor -> File and Code Templates
 */


@Composable
fun DetailSectionTitle(title: String, modifier: Modifier = Modifier) {
    Text(
        modifier = modifier,
        text = title,
        textAlign = TextAlign.Center,
        style = Typography.titleMedium
    )
}