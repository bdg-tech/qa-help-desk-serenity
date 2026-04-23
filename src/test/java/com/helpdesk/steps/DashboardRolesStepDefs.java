package com.helpdesk.steps;

import com.helpdesk.pages.DashboardPage;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step Definitions: Roles y Dashboard
 *
 * Cubre el feature: dashboard_por_rol.feature
 *
 * Verifica que cada rol ve las metricas, tabla y navegacion correctamente.
 * Los steps de login (Dado/Cuando) se reutilizan de LoginHelpDeskStepDefs.
 */
public class DashboardRolesStepDefs {

    DashboardPage dashboardPage;

    @Y("las metricas deberian ser visibles")
    public void lasMetricasDeberianSerVisibles() {
        assertThat(dashboardPage.isMetricsSectionVisible())
            .as("La seccion de metricas deberia estar visible")
            .isTrue();
    }

    @Y("la navegacion de tickets deberia estar disponible")
    public void laNavegacionDeTicketsDeberiaEstarDisponible() {
        assertThat(dashboardPage.isNavTicketsVisible())
            .as("El enlace de navegacion a Tickets deberia estar visible")
            .isTrue();
    }
}
