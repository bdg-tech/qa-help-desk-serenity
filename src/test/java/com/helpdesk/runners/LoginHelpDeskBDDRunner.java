package com.helpdesk.runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

/**
 * Runner BDD: Login Data-Driven (positivo y negativo)
 *
 * Ejecuta todos los features en features/login/:
 *   - login_data_driven.feature
 *   - login_negativo.feature
 *
 * Comando:
 *   mvn clean verify "-Dit.test=LoginHelpDeskBDDRunner"
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/login")
@ConfigurationParameter(
    key = GLUE_PROPERTY_NAME,
    value = "com.helpdesk.steps"
)
public class LoginHelpDeskBDDRunner {
}
