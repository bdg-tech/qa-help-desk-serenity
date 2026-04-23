package com.helpdesk.steps;

import com.helpdesk.pages.DashboardPage;
import com.helpdesk.pages.LoginHelpDeskPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step Definitions: Login y Dashboard de QA Help Desk
 *
 * Cubre los features:
 *   - login_data_driven.feature
 *   - login_negativo.feature
 *
 * Delega toda la interaccion en los Page Objects.
 */
public class LoginHelpDeskStepDefs {

    LoginHelpDeskPage loginPage;
    DashboardPage dashboardPage;

    // ==================== DADO (GIVEN) ====================

    @Dado("que el usuario abre QA Help Desk")
    public void queElUsuarioAbreQAHelpDesk() {
        loginPage.open();
    }

    // ==================== CUANDO (WHEN) ====================

    @Cuando("ingresa usuario {string} y contrasena {string}")
    public void ingresaUsuarioYContrasena(String usuario, String contrasena) {
        loginPage.enterUsername(usuario);
        loginPage.enterPassword(contrasena);
    }

    @Cuando("hace clic en iniciar sesion")
    public void haceClicEnIniciarSesion() {
        loginPage.clickLogin();
    }

    // ==================== ENTONCES (THEN) — Login Exitoso ====================

    @Entonces("deberia ver el Dashboard")
    public void deberiaVerElDashboard() {
        assertThat(dashboardPage.getPageTitle())
            .as("Titulo de la pagina tras login exitoso")
            .isEqualTo("Dashboard");
    }

    @Entonces("el nombre del usuario deberia ser {string}")
    public void elNombreDelUsuarioDeberiaSer(String nombreEsperado) {
        assertThat(dashboardPage.getUserDisplayName())
            .as("Nombre mostrado en el sidebar")
            .isEqualTo(nombreEsperado);
    }

    @Entonces("el rol deberia ser {string}")
    public void elRolDeberiaSer(String rolEsperado) {
        assertThat(dashboardPage.getUserRole())
            .as("Rol mostrado en el sidebar")
            .isEqualTo(rolEsperado);
    }

    // ==================== ENTONCES (THEN) — Login Fallido ====================

    @Entonces("deberia ver un mensaje de error que contiene {string}")
    public void deberiaVerMensajeDeErrorQueContiene(String mensajeEsperado) {
        assertThat(loginPage.isErrorMessageVisible())
            .as("El mensaje de error deberia ser visible")
            .isTrue();
        assertThat(loginPage.getErrorMessageText())
            .as("Texto del mensaje de error")
            .containsIgnoringCase(mensajeEsperado);
    }

    // ==================== ENTONCES (THEN) — Dashboard ====================

    @Entonces("las metricas deberian mostrar valores mayores o iguales a {int}")
    public void lasMetricasDeberianMostrarValoresMayoresOIgualesA(int minimo) {
        int total = Integer.parseInt(dashboardPage.getMetricTotal());
        assertThat(total)
            .as("Metrica total de tickets")
            .isGreaterThanOrEqualTo(minimo);
    }

    @Entonces("la tabla de tickets recientes deberia ser visible")
    public void laTablaDeTicketsRecientesDeberiaSerVisible() {
        assertThat(dashboardPage.isRecentTicketsTableVisible())
            .as("La tabla de tickets recientes es visible")
            .isTrue();
    }

    // ==================== ENTONCES (THEN) — Pagina de Login ====================

    @Entonces("deberia ver el titulo {string}")
    public void deberiaVerElTitulo(String tituloEsperado) {
        assertThat(loginPage.getLoginTitle())
            .as("Titulo de la pagina de login")
            .isEqualTo(tituloEsperado);
    }

    @Entonces("deberia permanecer en la pagina de login")
    public void deberiaPermanecerEnLaPaginaDeLogin() {
        assertThat(loginPage.isLoginFormVisible())
            .as("El formulario de login deberia seguir visible (HTML5 required impide envio)")
            .isTrue();
    }
}
