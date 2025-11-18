package net.iessochoa.sergiocontreras.doctorround.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iessochoa.sergiocontreras.doctorround.data.PatientRepository
import net.iessochoa.sergiocontreras.doctorround.model.Patient
import net.iessochoa.sergiocontreras.doctorround.ui.theme.DoctorRoundTheme
import net.iessochoa.sergiocontreras.doctorround.ui.theme.Typography

@Composable
fun PatientSummaryCard(
    patient: Patient,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier
        .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        )  {
            Image (
                painter = painterResource(patient.imageResId),
                modifier = Modifier
                    .size(96.dp)
                    .clip(shape = CircleShape),
                contentDescription = "Foto de perfil del paciente"
            )
            Column (
                modifier = Modifier
                    .padding(start = 16.dp)
                    .weight(1f)
            ) {
                Text (
                    text = patient.fullName,
                    style = Typography.titleMedium
                )
                Text(
                    text = "Habitacion: ${patient.room}"
                )

                Text (
                    text = "ID paciente: ${patient.id}"
                )
            }

            PatientConditionIcon(
                patient = patient
            )

        }

    }

}

@Preview(showBackground = true)
@Composable
private fun PatientSummaryCardPreview() {
    val patientPreview = PatientRepository.getPatients().first()
    DoctorRoundTheme() {
        PatientSummaryCard(
            patient = patientPreview,
            modifier = Modifier
        )
    }
}