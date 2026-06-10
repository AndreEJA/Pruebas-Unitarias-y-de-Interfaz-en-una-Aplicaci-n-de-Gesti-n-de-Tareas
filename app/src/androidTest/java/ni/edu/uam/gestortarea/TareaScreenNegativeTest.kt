package ni.edu.uam.gestortarea

import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import ni.edu.uam.gestortarea.ui.theme.TareaScreen
import org.junit.Ignore
import org.junit.Rule
import org.junit.Test

class TareaScreenNegativeTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Ignore("Prueba negativa: quitar esta anotación para demostrar que falla intencionalmente.")
    @Test
    fun pruebaNegativa_cantidadPendientesIncorrecta() {
        composeTestRule.setContent {
            TareaScreen()
        }

        composeTestRule
            .onNodeWithTag("campoTitulo")
            .performTextInput("Tarea negativa")

        composeTestRule
            .onNodeWithTag("btnAgregar")
            .performClick()

        // Esta validación es incorrecta a propósito.
        // Solo se agregó una tarea, por tanto debería decir Pendientes: 1.
        composeTestRule
            .onNodeWithTag("textoPendientes")
            .assertTextContains("Pendientes: 2")
    }
}