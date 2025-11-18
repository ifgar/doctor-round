package net.iessochoa.sergiocontreras.doctorround.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import net.iessochoa.sergiocontreras.doctorround.data.PatientRepository
import net.iessochoa.sergiocontreras.doctorround.ui.DoctorViewModel
import net.iessochoa.sergiocontreras.doctorround.ui.components.DetailSectionTitle
import net.iessochoa.sergiocontreras.doctorround.ui.components.PatientDiagnosis
import net.iessochoa.sergiocontreras.doctorround.ui.components.PatientSummaryCard
import net.iessochoa.sergiocontreras.doctorround.ui.components.PatientSymptomatology

@Composable
fun PatientDetailScreen(
    doctorViewModel: DoctorViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {

    val uiState = doctorViewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()
    val patient = uiState.value.selectedPatient ?: PatientRepository.getPatients().first()
    val onPainValueChange = { newLevel: Float ->
        doctorViewModel.onPainLevelChanged(newLevel)
    }

    val onNoteValueChange = {newNote: String ->
        doctorViewModel.onNoteChanged(newNote)
    }

    val context = LocalContext.current



    Column(
        modifier = modifier.verticalScroll(scrollState)
            .fillMaxSize()
            .padding(16.dp)
    )  {

        /** Paso 1: Estilar los textos **/
        DetailSectionTitle(
            "Identificación",
            modifier = Modifier.fillMaxWidth()
        )

        PatientSummaryCard(patient)

        HorizontalDivider(
            modifier = Modifier.fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        DetailSectionTitle(
            "Sintomatología",
            modifier = Modifier.fillMaxWidth()
        )
        PatientSymptomatology(
            patient= patient,
            onValueChange =  onPainValueChange
        )

        HorizontalDivider(
            modifier = Modifier.fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        DetailSectionTitle(
            "Diagnóstico",
            modifier = Modifier.fillMaxWidth()
        )

        PatientDiagnosis(
            patient = patient,
            onValueChange = onNoteValueChange
        )

        HorizontalDivider(
            modifier = Modifier.fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                doctorViewModel.onVisitSaved()
                Toast.makeText(context, "Cambios guardados", Toast.LENGTH_SHORT).show()

                // 2. Acción de Navegación: Volver a la lista
                // 'onBack' viene del NavHost y hace navController.popBackStack()
                // En principio esto no lo voy a evaluar en el examen
                onBack()
            },
        ) {
            Text("Actualizar")
        }
    }

}

