package net.iessochoa.sergiocontreras.doctorround.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import net.iessochoa.sergiocontreras.doctorround.data.PatientRepository
import net.iessochoa.sergiocontreras.doctorround.model.Patient


/**
 * ViewModel para gestionar la lógica de la UI relacionada con los pacientes.
 * Se encarga de mantener el estado, responder a eventos de la UI y comunicarse
 * con la capa de datos (repositorio).
 */
class DoctorViewModel: ViewModel() {

    // Flujo de estado mutable y privado para gestionar el estado de la UI.
    private val _uiState = MutableStateFlow(DoctorUiState())
    // StateFlow público e inmutable para que la UI observe los cambios de estado.
    val uiState: StateFlow<DoctorUiState> = _uiState.asStateFlow()

    init {
        // Carga la lista inicial de pacientes desde el repositorio.
        _uiState.update { currentState ->
            currentState.copy(
                patients = PatientRepository.getPatients()
            )
        }
    }
    /**
     * Actualiza el paciente seleccionado en el estado cuando el usuario elige uno de la lista.
     * @param patient El paciente que ha sido seleccionado.
     */
    fun onPatientSelected(patient: Patient) {
        _uiState.update { currentState ->
            currentState.copy (
                selectedPatient = patient
            )
        }
    }

    /**
     * Actualiza la nota de visita del paciente actualmente seleccionado.
     * @param newNote El nuevo texto de la nota de visita.
     */
    fun onNoteChanged(newNote: String) {
        _uiState.update { currentState ->
            currentState.copy(
                selectedPatient = currentState.selectedPatient?.copy(visitNote = newNote)
            )
        }
    }

    /**
     * Actualiza el nivel de dolor del paciente actualmente seleccionado.
     * @param newLevel El nuevo valor del nivel de dolor (0.0f a 10.0f).
     */
    fun onPainLevelChanged(newLevel: Float) {
        _uiState.update { currentState ->
            currentState.copy(
                selectedPatient = currentState.selectedPatient?.copy(painLevel = newLevel)
            )
        }
    }

    /**
     * Guarda los cambios realizados en un paciente en el repositorio.
     * @param patient El paciente con la información actualizada.
     */
    fun onVisitSaved() {

        // 1. Capturamos el paciente modificado del estado actual
        val modifiedPatient = _uiState.value.selectedPatient

        if (modifiedPatient != null) {
            // 2. Persistimos los datos en el repositorio
            PatientRepository.updatePatient(modifiedPatient)
            // 3. Actualizamos la lista para que la pantalla se entere
            _uiState.update { currentState ->
                // Nota: Para mejorar la eficiencia, en lugar de recargar toda la lista,
                // se podría actualizar solo el paciente modificado en la lista local.
                currentState.copy(
                    patients = PatientRepository.getPatients().toList()
                )
            }
        }

    }
}