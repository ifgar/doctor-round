# 🏥 Examen Parcial PMDM: Doctor Round

**Duración:** 120 minutos
**Modalidad:** Semipresencial
**Recursos Permitidos:** Repositorio personal, documentación offline. **SIN INTERNET.**

## 1. Contexto del Proyecto

Estás desarrollando **"Doctor Round"**, una aplicación para el seguimiento médico de pacientes en el Hospital de Wyzima (Capital de Temeria en el Universo de **The Witcher**).

Se te proporciona un proyecto base con la siguiente estructura:

```text
└───ui
    │   DoctorRoundApp.kt  <-- (Punto de entrada UI)
    │   DoctorViewModel.kt <-- (VACÍO - Debes implementarlo)
    │   DoctorUiState.kt   <-- (VACÍO - Opcional, para el estado)
    │
    ├───screens
    │       PatientListScreen.kt   <-- (UI Lista - Requiere refactorización)
    │       PatientDetailScreen.kt <-- (UI Detalle - A medio hacer)
    │
    └───components (Componentes ya listos para usar)
            PainBar.kt
            PatientCard.kt
            PatientSummary.kt
            ...
```

Actualmente, la aplicación muestra una lista de pacientes leída directamente del repositorio (mala práctica), la navegación no funciona y la pantalla de detalle está incompleta.

## 2\. Tareas a Realizar (10 Puntos)

Tu objetivo es profesionalizar la app implementando la arquitectura **MVVM**, la **Navegación** y terminando la **Interfaz de Usuario**.

### Tarea 1: Arquitectura MVVM (3 Puntos)

El archivo `DoctorViewModel.kt` está vacío. Debes implementarlo para gestionar los datos de la aplicación.

1.  Haz que la clase herede de `ViewModel`.
2.  Crea el estado necesario para:
    * La lista de pacientes (recupérala de `PatientRepository`).
    * El paciente seleccionado (`selectedPatient`).
    * Los campos del formulario de detalle: `visitNote` (String) y `painLevel` (Float).
3.  Implementa las funciones (eventos) para:
    * Seleccionar un paciente (`onPatientSelected`).
    * Actualizar la nota de visita (`onNoteChanged`).
    * Actualizar el nivel de dolor (`onPainLevelChanged`).

### Tarea 2: Refactorización de la Lista (1.5 Puntos)

Abre `ui/screens/PatientListScreen.kt`. Actualmente lee los datos directamente del `PatientRepository`.

1.  **Elimina** la lectura directa del repositorio.
2.  Haz que la pantalla reciba el `DoctorViewModel` y observe su estado.
3.  En el evento `onClick` de la `PatientCard`, llama a la función de seleccionar paciente del ViewModel y prepárate para navegar.

### Tarea 3: Navegación (2.5 Puntos)

Abre `ui/DoctorRoundApp.kt`. Actualmente llama directamente a la lista.

1.  Implementa un `NavHost` con dos destinos:
    * `"list"`: Muestra `PatientListScreen`.
    * `"detail"`: Muestra `PatientDetailScreen`.
2.  Configura la navegación para que al pulsar un paciente en la lista, se transicione a la pantalla de detalle.
3.  En la pantalla de detalle, el botón de "Guardar/Volver" debe regresar a la lista (`popBackStack`).

### Tarea 4: Pantalla de Detalle (3 Puntos)

Abre `ui/screens/PatientDetailScreen.kt`. Completa la interfaz para que sea funcional:

1.  **Cabecera:** Usa el componente `PatientSummary` (ya existente en `ui/components`) pasándole el paciente seleccionado del ViewModel.
2.  **Sintomatología (Dolor):**
    * Modifica o sustituye `PainBar` para usar un **`Slider`** (0 a 10) que permita al médico editar el nivel de dolor.
    * Conéctalo al estado `painLevel` del ViewModel.
3.  **Diagnóstico (Nota):**
    * Completa el componente `PatientDiagnosis` usando un **`OutlinedTextField`** para escribir la nota de evolución.
    * Conéctalo al estado `visitNote` del ViewModel.

-----

## 📋 Rúbrica de Evaluación

| Criterio | Puntuación | Descripción |
| :--- | :--- | :--- |
| **Arquitectura (MVVM)** | **3.0 pts** | Crea el ViewModel, expone el estado correctamente (State/Flow) y gestiona la lógica de selección y actualización sin errores. |
| **Navegación** | **2.5 pts** | Configura el `NavHost`, define las rutas y la navegación fluye correctamente en ambos sentidos (Ida y Vuelta). |
| **UI y Componentes** | **3.0 pts** | Implementa correctamente el `Slider` y el `TextField` en la pantalla de detalle. Reutiliza `PatientSummary` correctamente. La UI es reactiva a los cambios. |
| **Integración** | **1.5 pts** | La lista (`PatientListScreen`) ha sido refactorizada correctamente para usar el ViewModel en lugar del Repositorio directo. |
| **Bonus** | **+1.0 pt** | Uso de `stringResources` para los textos fijos (+0.5). Lógica visual extra (ej: cambiar color del Slider según el dolor) (+0.5). |

-----