package net.iessochoa.sergiocontreras.doctorround.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import net.iessochoa.sergiocontreras.doctorround.model.Patient
import net.iessochoa.sergiocontreras.doctorround.ui.DoctorViewModel
import net.iessochoa.sergiocontreras.doctorround.ui.components.PatientListCard

/**
 * Muestra una lista de pacientes en una `LazyColumn`.
 *
 * @param modifier Modificador para personalizar el layout.
 * @param doctorViewModel El [DoctorViewModel] que contiene el estado de la UI.
 * @param onNavigateToPatient Lambda que se invoca al hacer clic en un paciente,
 * para navegar a la pantalla de detalles.
 */
@Composable
fun PatientListScreen(
    modifier: Modifier = Modifier,
    doctorViewModel: DoctorViewModel = viewModel(),
    onNavigateToPatient: (Patient) -> Unit,
) {

    // Recolecta el estado de la UI desde el ViewModel.
    val uiState by doctorViewModel.uiState.collectAsState()
    val patients = uiState.patients

    // `LazyColumn` es la versión de Jetpack Compose para listas reciclables (como RecyclerView).
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp), // Espaciado interno para toda la lista.
        verticalArrangement = Arrangement.spacedBy(8.dp) // Espacio entre cada elemento.
    ) {
        // `items` es un constructor de `LazyListScope` que crea un elemento por cada ítem de una lista.
        items(patients) { patient ->
            PatientListCard(
                patient = patient,
                onClick = { onNavigateToPatient(patient) } // Navega al hacer clic.
            )
        }
    }
}

/**
@Preview(showBackground = true)
@Composable
fun PatientListScreenPreview() {
    DoctorRoundTheme {
        PatientListScreen()
    }
}
 **/
