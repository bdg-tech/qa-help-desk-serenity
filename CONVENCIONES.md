# Convenciones del Equipo — QA Help Desk Automation

## 1. Estructura de carpetas

```
src/test/
├── java/com/helpdesk/
│   ├── pages/          ← Page Objects (una clase por pagina)
│   ├── steps/          ← Step Definitions (una clase por feature o grupo)
│   └── runners/        ← Runners BDD (uno por suite o feature)
└── resources/
    ├── features/
    │   ├── login/      ← Features de login (positivo y negativo)
    │   ├── logout/     ← Features de logout y re-login
    │   ├── dashboard/  ← Features del dashboard (roles, permisos)
    │   └── tickets/    ← Features de la seccion de tickets
    ├── serenity.conf   ← Configuracion de Serenity y WebDriver
    ├── junit-platform.properties
    └── logback-test.xml
```

**Por que esta estructura:** agrupa por funcionalidad de la aplicacion, no por tipo de clase. Facilita encontrar todo lo relacionado con una seccion.

---

## 2. Idioma

| Artefacto            | Idioma   | Ejemplo                                    |
|----------------------|----------|---------------------------------------------|
| Features (.feature)  | Español  | `Dado que el usuario abre QA Help Desk`     |
| Step Definitions     | Español  | `@Dado("que el usuario abre QA Help Desk")` |
| Nombres de clase     | Inglés   | `LoginHelpDeskPage`, `DashboardPage`        |
| Variables y metodos  | Inglés   | `getUserDisplayName()`, `loginButton`       |
| Comentarios          | Español  | `// Método para cerrar sesión`              |

---

## 3. Nomenclatura

### Page Objects

- Formato: `XxxPage.java`
- Ejemplos:
  - ✅ `LoginHelpDeskPage`, `DashboardPage`, `TicketsPage`
  - ❌ `Login`, `PaginaLogin`, `login_page`

### Step Definitions

- Formato: `XxxStepDefs.java`
- Ejemplos:
  - ✅ `LoginHelpDeskStepDefs`, `LogoutStepDefs`, `TicketsStepDefs`
  - ❌ `LoginSteps`, `StepDefinitionsLogin`, `pasos_login`

### Runners

- Formato: `XxxBDDRunner.java`
- Ejemplos:
  - ✅ `LoginHelpDeskBDDRunner`, `DashboardRolesBDDRunner`
  - ❌ `LoginRunner`, `TestLogin`, `runner1`

### Features

- Formato: `nombre_descriptivo.feature`
- Ejemplos:
  - ✅ `login_data_driven.feature`, `logout_y_relogin.feature`
  - ❌ `test1.feature`, `Login.feature`, `mis_tests.feature`

---

## 4. Localizadores

Prioridad de selectores (de mayor a menor preferencia):

1. **`data-test`** (siempre primero): `[data-test='btn-login']`
2. **`id`** (si no hay data-test): `#login-button`
3. **CSS selector** (si no hay id): `.login-form .submit-btn`
4. **XPath** (ultimo recurso, evitar): `//button[@type='submit']`

Ejemplo correcto:
```java
@FindBy(css = "[data-test='btn-login']")
private WebElementFacade loginButton;
```

Ejemplo incorrecto:
```java
@FindBy(xpath = "//button[text()='Iniciar Sesión']")
private WebElementFacade loginButton;
```

---

## 5. Esperas

### Usar `waitUntilVisible()` cuando:
- El elemento aparece tras una navegacion o transicion (ej: dashboard tras login)
- El elemento se carga de forma asincrona

```java
public String getPageTitle() {
    pageTitle.waitUntilVisible();   // ← espera porque depende de la carga
    return pageTitle.getText();
}
```

### NO usar `waitUntilVisible()` cuando:
- El elemento ya esta presente en la pagina (ej: verificar visibilidad actual)
- Se consulta si un elemento es visible o no (metodos `isXxxVisible()`)

```java
public boolean isLoginFormVisible() {
    return loginButton.isCurrentlyVisible();  // ← no espera, consulta estado actual
}
```

---

## 6. Assertions

Siempre usar `.as("descripcion")` en AssertJ para mensajes de error claros:

Correcto:
```java
assertThat(dashboardPage.getUserDisplayName())
    .as("Nombre mostrado en el sidebar")
    .isEqualTo("Ana Martínez");
```

Incorrecto:
```java
assertThat(dashboardPage.getUserDisplayName())
    .isEqualTo("Ana Martínez");  // ← sin descripcion, el error no es claro
```

---

## 7. Reutilizacion

### Crear nueva clase Step Definitions cuando:
- Se automatiza una funcionalidad completamente nueva (ej: tickets, reportes)
- Los steps son independientes de los existentes

### Agregar a una clase existente cuando:
- Se extienden steps de la misma funcionalidad
- El step nuevo comparte el mismo contexto (mismos Page Objects)

### Page Objects — sin assertions:
```java
// ✅ Correcto: Page Object retorna datos
public String getUserRole() {
    return userRole.getText();
}

// ❌ Incorrecto: Page Object valida
public void verifyUserRole(String expected) {
    assertThat(userRole.getText()).isEqualTo(expected);
}
```

---

## 8. Comandos utiles

```bash
# Configurar JAVA_HOME (cada sesion nueva)
$env:JAVA_HOME = "C:\Users\TU_USUARIO\.jdks\ms-21.0.8"

# Compilar sin ejecutar tests
mvn clean compile

# Ejecutar toda la suite
mvn clean verify

# Ejecutar un runner especifico
mvn clean verify "-Dit.test=LoginHelpDeskBDDRunner"
mvn clean verify "-Dit.test=LoginNegativoBDDRunner"
mvn clean verify "-Dit.test=LogoutReloginBDDRunner"
mvn clean verify "-Dit.test=DashboardRolesBDDRunner"
mvn clean verify "-Dit.test=TicketsBDDRunner"

# Generar solo reportes (sin re-ejecutar)
mvn serenity:aggregate

# Ver reporte
start target/site/serenity/index.html
```
