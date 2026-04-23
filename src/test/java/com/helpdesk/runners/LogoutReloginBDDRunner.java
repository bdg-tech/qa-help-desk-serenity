package com.helpdesk.runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

/**
 * Runner BDD: Logout y Re-login
 *
 * Ejecuta: logout_y_relogin.feature
 *
 * Comando:
 *   mvn clean verify "-Dit.test=LogoutReloginBDDRunner"
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/logout")
@ConfigurationParameter(
    key = GLUE_PROPERTY_NAME,
    value = "com.helpdesk.steps"
)
public class LogoutReloginBDDRunner {
}
