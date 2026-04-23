package com.helpdesk.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Page Object: Pagina de Tickets de QA Help Desk
 *
 * Seccion de gestion de tickets accesible desde el sidebar.
 * Permite buscar, filtrar y ver la lista de tickets.
 *
 * Localizadores data-test encontrados:
 *   - input-search: campo de busqueda
 *   - filter-status: filtro por estado
 *   - filter-priority: filtro por prioridad
 *   - filter-category: filtro por categoria
 *   - btn-apply-filters: boton aplicar filtros
 *   - btn-clear-filters: boton limpiar filtros
 *   - results-count: contador de tickets
 *   - sort-by: selector de ordenamiento
 *   - ticket-row: filas de tickets en la tabla
 *   - page-title: titulo de la pagina
 */
public class TicketsPage extends PageObject {

    // ==================== ELEMENTOS — BUSQUEDA Y FILTROS ====================

    @FindBy(css = "[data-test='input-search']")
    private WebElementFacade searchInput;

    @FindBy(css = "[data-test='filter-status']")
    private WebElementFacade filterStatus;

    @FindBy(css = "[data-test='filter-priority']")
    private WebElementFacade filterPriority;

    @FindBy(css = "[data-test='filter-category']")
    private WebElementFacade filterCategory;

    @FindBy(css = "[data-test='btn-apply-filters']")
    private WebElementFacade btnFilter;

    @FindBy(css = "[data-test='btn-clear-filters']")
    private WebElementFacade btnClearFilters;

    // ==================== ELEMENTOS — TABLA Y CONTEO ====================

    @FindBy(css = "[data-test='results-count']")
    private WebElementFacade ticketsCount;

    @FindBy(css = "[data-test='sort-by']")
    private WebElementFacade sortSelect;

    @FindBy(css = "[data-test='ticket-row']")
    private List<WebElementFacade> ticketRows;

    @FindBy(css = "[data-test='page-title']")
    private WebElementFacade pageTitle;

    @FindBy(css = "[data-test='empty-state']")
    private WebElementFacade emptyState;

    // ==================== ACCIONES ====================

    public void searchFor(String text) {
        searchInput.waitUntilVisible();
        searchInput.clear();
        searchInput.type(text);
    }

    public void selectStatusFilter(String status) {
        filterStatus.waitUntilVisible();
        filterStatus.selectByVisibleText(status);
    }

    public void selectPriorityFilter(String priority) {
        filterPriority.waitUntilVisible();
        filterPriority.selectByVisibleText(priority);
    }

    public void selectCategoryFilter(String category) {
        filterCategory.waitUntilVisible();
        filterCategory.selectByVisibleText(category);
    }

    public void clickFilter() {
        btnFilter.click();
    }

    public void clickClearFilters() {
        btnClearFilters.click();
    }

    // ==================== CONSULTAS ====================

    public String getPageTitle() {
        pageTitle.waitUntilVisible();
        return pageTitle.getText();
    }

    public String getTicketsCountText() {
        ticketsCount.waitUntilVisible();
        return ticketsCount.getText();
    }

    public int getTicketRowCount() {
        return ticketRows.size();
    }

    public boolean isTicketsListVisible() {
        return !ticketRows.isEmpty();
    }

    public boolean isEmptyStateVisible() {
        return emptyState.isCurrentlyVisible();
    }

    public boolean isSearchInputVisible() {
        return searchInput.isCurrentlyVisible();
    }

    public boolean isFilterSectionVisible() {
        return filterStatus.isCurrentlyVisible()
            && filterPriority.isCurrentlyVisible()
            && filterCategory.isCurrentlyVisible();
    }
}
