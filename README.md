# QA Help Desk — Suite de Automatización

Suite completa de pruebas automatizadas para [QA Help Desk](https://bdg-tech.github.io/qa-help-desk/) usando **Serenity BDD 5.3.3**, **Java 21**, **JUnit 5**, **Cucumber** y **Maven**.

## Stack

| Tecnología     | Versión |
|----------------|---------|
| Java           | 21      |
| Serenity BDD   | 5.3.3   |
| JUnit 5        | 6.0.3   |
| Cucumber       | 7.34.2  |
| AssertJ        | 3.27.7  |
| Maven          | 3.9+    |

## Estructura del proyecto

```
src/test/
├── java/com/helpdesk/
│   ├── pages/          ← Page Objects (LoginHelpDeskPage, DashboardPage, TicketsPage)
│   ├── steps/          ← Step Definitions (5 clases, una por responsabilidad)
│   └── runners/        ← Runners BDD (5 runners, ejecucion independiente)
└── resources/
    └── features/
        ├── login/      ← login_data_driven, login_negativo
        ├── logout/     ← logout_y_relogin
        ├── dashboard/  ← dashboard_por_rol
        └── tickets/    ← tickets_listado
```

## Cobertura de pruebas

| Suite                  | Feature                     | Escenarios | Tipo               |
|------------------------|-----------------------------|------------|--------------------|
| Login Data-Driven      | `login_data_driven.feature` | 8          | Positivo + Negativo |
| Login Negativo         | `login_negativo.feature`    | 9          | Frontera + Negativo |
| Logout y Re-login      | `logout_y_relogin.feature`  | 3          | Funcional           |
| Dashboard por Rol      | `dashboard_por_rol.feature` | 3          | Permisos            |
| Tickets                | `tickets_listado.feature`   | 2          | Navegacion          |
| **Total**              |                             | **25**     |                     |

## Cómo ejecutar

```bash
# 1. Configurar JAVA_HOME
$env:JAVA_HOME = "C:\Users\TU_USUARIO\.jdks\ms-21.0.8"

# 2. Ejecutar toda la suite
mvn clean verify

# 3. Ejecutar un runner específico
mvn clean verify "-Dit.test=LoginHelpDeskBDDRunner"
mvn clean verify "-Dit.test=LoginNegativoBDDRunner"
mvn clean verify "-Dit.test=LogoutReloginBDDRunner"
mvn clean verify "-Dit.test=DashboardRolesBDDRunner"
mvn clean verify "-Dit.test=TicketsBDDRunner"

# 4. Ver reporte de Serenity
start target/site/serenity/index.html
```

## Patrones aplicados

- **Page Object Model (POM):** una clase por pagina, sin assertions
- **BDD con Cucumber:** features en español con `# language: es`
- **Data-Driven Testing:** `Esquema del escenario` con `Ejemplos`
- **Separacion de responsabilidades:** Step Definitions delegan en Page Objects
- **Reutilizacion:** steps comunes compartidos via glue comun

## Convenciones

Ver [CONVENCIONES.md](CONVENCIONES.md) para la guia completa de estilo y nomenclatura.

## Bugs documentados

- La aplicacion no hace `trim()` del usuario — `" admin "` no es tratado igual que `"admin"` (documentado en `login_negativo.feature`)

## Aplicación bajo prueba

**QA Help Desk:** https://bdg-tech.github.io/qa-help-desk/

| Usuario    | Contraseña    | Rol            |
|------------|---------------|----------------|
| admin      | admin123      | Administrador  |
| soporte    | soporte123    | Soporte        |
| usuario    | usuario123    | Usuario        |
| bloqueado  | bloqueado123  | Cuenta bloqueada |
| error      | error123      | Error servidor |
