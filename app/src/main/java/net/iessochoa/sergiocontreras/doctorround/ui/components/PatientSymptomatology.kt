package net.iessochoa.sergiocontreras.doctorround.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import net.iessochoa.sergiocontreras.doctorround.data.PatientRepository
import net.iessochoa.sergiocontreras.doctorround.model.Patient
import net.iessochoa.sergiocontreras.doctorround.ui.theme.DoctorRoundTheme

@Composable
fun PatientSymptomatology(
    patient: Patient,
    modifier: Modifier = Modifier,
    onValueChange: (Float) -> Unit,
) {
    Column(modifier = modifier) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Nivel de dolor", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = patient.painMessage, // Propiedad de extensión (ver abajo)
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            Box(
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "%.1f".format(patient.painLevel),
                    style = MaterialTheme.typography.labelSmall,
                )
                CircularProgressIndicator(
                    progress = { patient.painLevel / 10f }, // Normalizado a 0.0-1.0
                    color = patient.painColor, // Color dinámico
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                )
            }
        }

        Slider(
            value = patient.painLevel,
            valueRange = 0f..10f,
            steps = 19,  /* De 0.5 en 0.5 es lo mejor */
            onValueChange = onValueChange,
        )
    }
}





@Preview (showBackground = true)
@Composable
private fun PatientSymptomatologyPreview() {
    val patientPreview = PatientRepository.getPatients().first()
    DoctorRoundTheme() {
        PatientSymptomatology(patientPreview) {}
    }
}

