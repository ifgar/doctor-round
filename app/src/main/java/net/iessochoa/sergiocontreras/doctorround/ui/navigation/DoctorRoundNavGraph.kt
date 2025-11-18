package net.iessochoa.sergiocontreras.doctorround.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import net.iessochoa.sergiocontreras.doctorround.ui.DoctorViewModel
import net.iessochoa.sergiocontreras.doctorround.ui.screens.PatientDetailScreen
import net.iessochoa.sergiocontreras.doctorround.ui.screens.PatientListScreen

@Composable
fun DoctorRoundNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {

    val doctorViewModel: DoctorViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = PatientListDestination.route, // 1. ¿Dónde empieza la app?
        modifier = modifier
    ) {

        // --- PANTALLA 1: LISTA ---
        composable(route = PatientListDestination.route) {
            PatientListScreen(
                // Pasamos el ViewModel o el estado necesario
                doctorViewModel = doctorViewModel,
                // Evento de navegación: Al hacer click en una paciente
                onNavigateToPatient = { patientSelected ->
                    // 1. Guardamos la selección en el ViewModel (Shared State)
                    doctorViewModel.onPatientSelected(patientSelected)

                    // 2. Navegamos al detalle (sin pasar argumentos complejos, el VM ya sabe cuál es)
                    navController.navigate(PatientDetailDestination.route)
                }
            )
        }

        // --- PANTALLA 2: DETALLE ---
        composable(route = PatientDetailDestination.route) {
            PatientDetailScreen(
                // Al usar el MISMO viewModel, esta pantalla ya sabe qué receta se seleccionó
                doctorViewModel = doctorViewModel,
                // Evento para volver atrás
                onBack = { navController.popBackStack() }
            )
        }

    }
}