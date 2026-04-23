package com.helpdesk.steps;

import com.helpdesk.pages.DashboardPage;
import com.helpdesk.pages.LoginHelpDeskPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step Definitions: Logout y Re-login
 *
 * Cubre el feature: logout_y_relogin.feature
 *
 * Separado de LoginHelpDeskStepDefs para mantener responsabilidad unica.
 * Reutiliza los steps de login existentes (Dado/Cuando) y solo agrega
 * los steps especificos de logout.
 */
public class LogoutStepDefs {

    LoginHelpDeskPage loginPage;
    DashboardPage dashboardPage;

    // ==================== CUANDO (WHEN) ====================

    @Cuando("el usuario hace clic en cerrar sesion")
    public void elUsuarioHaceClicEnCerrarSesion() {
        dashboardPage.clickLogout();
    }

    // ==================== ENTONCES (THEN) ====================

    @Entonces("deberia ver el formulario de login")
    public void deberiaVerElFormularioDeLogin() {
        assertThat(loginPage.isLoginFormVisible())
            .as("El formulario de login deberia estar visible tras logout")
            .isTrue();
    }

    @Y("el campo de usuario deberia estar vacio")
    public void elCampoDeUsuarioDeberiaEstarVacio() {
        assertThat(loginPage.getUsernameFieldValue())
            .as("El campo de usuario deberia estar vacio tras logout")
            .isEmpty();
    }

    @Y("el campo de contrasena deberia estar vacio")
    public void elCampoDeContrasenaDeberiaEstarVacio() {
        assertThat(loginPage.getPasswordFieldValue())
            .as("El campo de contrasena deberia estar vacio tras logout")
            .isEmpty();
    }
}
