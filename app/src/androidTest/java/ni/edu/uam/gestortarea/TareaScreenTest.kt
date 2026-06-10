package ni.edu.uam.gestortarea

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import ni.edu.uam.gestortarea.ui.theme.TareaScreen
import org.junit.Rule
import org.junit.Test

class TareaScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun agregarTarea_tareaApareceEnPantalla() {
        composeTestRule.setContent {
            TareaScreen()
        }

        composeTestRule
            .onNodeWithTag("campoTitulo")
            .performTextInput("Comprar cuaderno")

        composeTestRule
            .onNodeWithTag("btnAgregar")
            .performClick()

        composeTestRule
            .onNodeWithText("Comprar cuaderno")
            .assertIsDisplayed()
    }

    @Test
    fun botonAgregar_respondeAlClickCorrectamente() {
        composeTestRule.setContent {
            TareaScreen()
        }

        composeTestRule
            .onNodeWithTag("campoTitulo")
            .performTextInput("Estudiar pruebas")

        composeTestRule
            .onNodeWithTag("btnAgregar")
            .performClick()

        composeTestRule
            .onNodeWithTag("textoPendientes")
            .assertTextContains("Pendientes: 1")
    }

    @Test
    fun eliminarTarea_tareaDesapareceDeLaLista() {
        composeTestRule.setContent {
            TareaScreen()
        }

        composeTestRule
            .onNodeWithTag("campoTitulo")
            .performTextInput("Tarea para eliminar")

        composeTestRule
            .onNodeWithTag("btnAgregar")
            .performClick()

        composeTestRule
            .onNodeWithTag("btnEliminar_1")
            .performClick()

        composeTestRule
            .onNodeWithText("Tarea para eliminar")
            .assertDoesNotExist()
    }

    @Test
    fun mostrarPendientes_cantidadEsCorrecta() {
        composeTestRule.setContent {
            TareaScreen()
        }

        composeTestRule
            .onNodeWithTag("campoTitulo")
            .performTextInput("Tarea 1")

        composeTestRule
            .onNodeWithTag("btnAgregar")
            .performClick()

        composeTestRule
            .onNodeWithTag("campoTitulo")
            .performTextInput("Tarea 2")

        composeTestRule
            .onNodeWithTag("btnAgregar")
            .performClick()

        composeTestRule
            .onNodeWithTag("check_1")
            .performClick()

        composeTestRule
            .onNodeWithTag("textoPendientes")
            .assertTextContains("Pendientes: 1")
    }

    @Test
    fun campoEntrada_aceptaTextoCorrectamente() {
        composeTestRule.setContent {
            TareaScreen()
        }

        composeTestRule
            .onNodeWithTag("campoTitulo")
            .performTextInput("Nueva tarea")

        composeTestRule
            .onNodeWithTag("campoTitulo")
            .assertTextContains("Nueva tarea")
    }
}