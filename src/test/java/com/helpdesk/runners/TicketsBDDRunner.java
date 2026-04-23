package com.helpdesk.runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

/**
 * Runner BDD: Seccion de Tickets
 *
 * Ejecuta: tickets_listado.feature
 *
 * Comando:
 *   mvn clean verify "-Dit.test=TicketsBDDRunner"
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/tickets")
@ConfigurationParameter(
    key = GLUE_PROPERTY_NAME,
    value = "com.helpdesk.steps"
)
public class TicketsBDDRunner {
}
