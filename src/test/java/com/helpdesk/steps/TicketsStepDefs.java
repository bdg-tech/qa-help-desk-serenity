package com.helpdesk.steps;

import com.helpdesk.pages.DashboardPage;
import com.helpdesk.pages.TicketsPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step Definitions: Seccion de Tickets
 *
 * Cubre el feature: tickets_listado.feature
 *
 * Los steps de login y dashboard (Antecedentes) se reutilizan
 * de LoginHelpDeskStepDefs.
 */
public class TicketsStepDefs {

    DashboardPage dashboardPage;
    TicketsPage ticketsPage;

    // ==================== CUANDO (WHEN) ====================

    @Cuando("el usuario navega a la seccion de tickets")
    public void elUsuarioNavegaALaSeccionDeTickets() {
        dashboardPage.clickNavTickets();
    }

    // ==================== ENTONCES (THEN) ====================

    @Entonces("deberia ver la pagina de tickets")
    public void deberiaVerLaPaginaDeTickets() {
        assertThat(ticketsPage.getPageTitle())
            .as("Titulo de la pagina de tickets")
            .containsIgnoringCase("Tickets");
    }

    @Y("el campo de busqueda deberia estar visible")
    public void elCampoDeBusquedaDeberiaEstarVisible() {
        assertThat(ticketsPage.isSearchInputVisible())
            .as("El campo de busqueda deberia estar visible")
            .isTrue();
    }

    @Y("los filtros deberian estar visibles")
    public void losFiltrosDeberianEstarVisibles() {
        assertThat(ticketsPage.isFilterSectionVisible())
            .as("Los filtros de estado, prioridad y categoria deberian estar visibles")
            .isTrue();
    }

    @Y("el contador de tickets deberia ser visible")
    public void elContadorDeTicketsDeberiaSerVisible() {
        String countText = ticketsPage.getTicketsCountText();
        assertThat(countText)
            .as("El contador de tickets deberia mostrar un valor")
            .isNotEmpty();
    }
}
