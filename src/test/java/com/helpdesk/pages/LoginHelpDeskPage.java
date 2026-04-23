package com.helpdesk.pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object: Login de QA Help Desk
 *
 * Usuarios disponibles:
 *   admin/admin123         -> Administrador (Ana Martínez)
 *   soporte/soporte123     -> Soporte (Carlos López)
 *   usuario/usuario123     -> Usuario (María García)
 *   lento/lento123         -> login con delay de 3s
 *   bloqueado/bloqueado123 -> error "cuenta bloqueada"
 *   error/error123         -> error "Error inesperado del servidor"
 */
@DefaultUrl("https://bdg-tech.github.io/qa-help-desk/")
public class LoginHelpDeskPage extends PageObject {

    // ==================== ELEMENTOS ====================

    @FindBy(css = "[data-test='input-username']")
    private WebElementFacade usernameField;

    @FindBy(css = "[data-test='input-password']")
    private WebElementFacade passwordField;

    @FindBy(css = "[data-test='btn-login']")
    private WebElementFacade loginButton;

    @FindBy(css = "[data-test='error-message']")
    private WebElementFacade errorMessage;

    @FindBy(css = "[data-test='login-title']")
    private WebElementFacade loginTitle;

    // ==================== ACCIONES ====================

    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.type(username);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.type(password);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public void loginWith(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    // ==================== CONSULTAS ====================

    public boolean isErrorMessageVisible() {
        return errorMessage.isCurrentlyVisible();
    }

    public String getErrorMessageText() {
        errorMessage.waitUntilVisible();
        return errorMessage.getText();
    }

    public String getLoginTitle() {
        return loginTitle.getText();
    }

    public boolean isLoginFormVisible() {
        return loginButton.isCurrentlyVisible();
    }

    public String getUsernameFieldValue() {
        return usernameField.getValue();
    }

    public String getPasswordFieldValue() {
        return passwordField.getValue();
    }

    public boolean isLoginButtonEnabled() {
        return loginButton.isEnabled();
    }
}
