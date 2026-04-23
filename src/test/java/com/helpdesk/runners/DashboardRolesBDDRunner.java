package com.helpdesk.runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

/**
 * Runner BDD: Dashboard — Roles y Permisos
 *
 * Ejecuta: dashboard_por_rol.feature
 *
 * Comando:
 *   mvn clean verify "-Dit.test=DashboardRolesBDDRunner"
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/dashboard")
@ConfigurationParameter(
    key = GLUE_PROPERTY_NAME,
    value = "com.helpdesk.steps"
)
public class DashboardRolesBDDRunner {
}
