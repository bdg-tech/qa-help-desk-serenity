package com.helpdesk.runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

/**
 * Runner BDD: Suite negativa exhaustiva de login
 *
 * Ejecuta solo login_negativo.feature de forma independiente.
 * Separado del runner positivo para ejecucion aislada.
 *
 * Comando:
 *   mvn clean verify "-Dit.test=LoginNegativoBDDRunner"
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/login/login_negativo.feature")
@ConfigurationParameter(
    key = GLUE_PROPERTY_NAME,
    value = "com.helpdesk.steps"
)
public class LoginNegativoBDDRunner {
}
