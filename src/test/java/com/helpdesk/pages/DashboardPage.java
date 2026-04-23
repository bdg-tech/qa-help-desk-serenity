package com.helpdesk.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object: Dashboard de QA Help Desk
 *
 * Pagina principal tras login exitoso.
 * Contiene metricas, tabla de tickets recientes y graficos.
 *
 * Elementos comunes a todos los roles:
 *   - Metricas (total, abiertos, en progreso, resueltos)
 *   - Tabla de tickets recientes
 *   - Navegacion (Dashboard, Tickets, Crear Ticket, Desafios QA)
 *   - Nombre y rol del usuario en el sidebar
 */
public class DashboardPage extends PageObject {

    // ==================== ELEMENTOS — HEADER/SIDEBAR ====================

    @FindBy(css = "[data-test='page-title']")
    private WebElementFacade pageTitle;

    @FindBy(css = "[data-test='user-display-name']")
    private WebElementFacade userDisplayName;

    @FindBy(css = "[data-test='user-role']")
    private WebElementFacade userRole;

    @FindBy(css = "[data-test='btn-logout']")
    private WebElementFacade logoutButton;

    // ==================== ELEMENTOS — METRICAS ====================

    @FindBy(css = "[data-test='metric-total-value']")
    private WebElementFacade metricTotal;

    @FindBy(css = "[data-test='metric-open-value']")
    private WebElementFacade metricOpen;

    @FindBy(css = "[data-test='metric-in-progress-value']")
    private WebElementFacade metricInProgress;

    @FindBy(css = "[data-test='metric-resolved-value']")
    private WebElementFacade metricResolved;

    // ==================== ELEMENTOS — TABLA ====================

    @FindBy(css = "[data-test='recent-tickets-table']")
    private WebElementFacade recentTicketsTable;

    @FindBy(css = "[data-test='recent-tickets-title']")
    private WebElementFacade recentTicketsTitle;

    // ==================== ELEMENTOS — NAVEGACION ====================

    @FindBy(css = "[data-test='nav-dashboard']")
    private WebElementFacade navDashboard;

    @FindBy(css = "[data-test='nav-tickets']")
    private WebElementFacade navTickets;

    @FindBy(css = "[data-test='nav-create-ticket']")
    private WebElementFacade navCreateTicket;

    @FindBy(css = "[data-test='nav-challenges']")
    private WebElementFacade navChallenges;

    // ==================== ELEMENTOS — SECCIONES ====================

    @FindBy(css = "[data-test='metrics-section']")
    private WebElementFacade metricsSection;

    // ==================== CONSULTAS — USUARIO ====================

    public String getPageTitle() {
        pageTitle.waitUntilVisible();
        return pageTitle.getText();
    }

    public String getUserDisplayName() {
        userDisplayName.waitUntilVisible();
        return userDisplayName.getText();
    }

    public String getUserRole() {
        userRole.waitUntilVisible();
        return userRole.getText();
    }

    public boolean isDashboardVisible() {
        return pageTitle.isCurrentlyVisible();
    }

    // ==================== CONSULTAS — METRICAS ====================

    public String getMetricTotal() {
        return metricTotal.getText();
    }

    public String getMetricOpen() {
        return metricOpen.getText();
    }

    public String getMetricInProgress() {
        return metricInProgress.getText();
    }

    public String getMetricResolved() {
        return metricResolved.getText();
    }

    // ==================== CONSULTAS — TABLA ====================

    public boolean isRecentTicketsTableVisible() {
        return recentTicketsTable.isCurrentlyVisible();
    }

    // ==================== CONSULTAS — SECCIONES ====================

    public boolean isMetricsSectionVisible() {
        return metricsSection.isCurrentlyVisible();
    }

    public boolean isNavTicketsVisible() {
        return navTickets.isCurrentlyVisible();
    }

    // ==================== ACCIONES ====================

    public void clickLogout() {
        logoutButton.waitUntilVisible();
        logoutButton.click();
    }

    public void clickNavTickets() {
        navTickets.waitUntilVisible();
        navTickets.click();
    }

    public void clickNavCreateTicket() {
        navCreateTicket.waitUntilVisible();
        navCreateTicket.click();
    }
}
