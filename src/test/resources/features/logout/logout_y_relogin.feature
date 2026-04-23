# language: es
Característica: Flujo de logout y re-login en QA Help Desk
  Como equipo de QA
  Quiero validar que el ciclo logout - re-login funciona correctamente
  Para asegurar que las sesiones se manejan de forma segura

  # ===================================================================
  # Reto 4 — Logout y re-login
  # Valida: logout regresa a login, formulario vacio, re-login con otro usuario
  # ===================================================================

  Escenario: Logout regresa a la pantalla de login
    Dado que el usuario abre QA Help Desk
    Cuando ingresa usuario "admin" y contrasena "admin123"
    Y hace clic en iniciar sesion
    Entonces deberia ver el Dashboard
    Cuando el usuario hace clic en cerrar sesion
    Entonces deberia ver el formulario de login

  Escenario: Tras logout el formulario de login se muestra vacio
    Dado que el usuario abre QA Help Desk
    Cuando ingresa usuario "admin" y contrasena "admin123"
    Y hace clic en iniciar sesion
    Entonces deberia ver el Dashboard
    Cuando el usuario hace clic en cerrar sesion
    Entonces deberia ver el formulario de login
    Y el campo de usuario deberia estar vacio
    Y el campo de contrasena deberia estar vacio

  Escenario: Re-login con un usuario distinto tras logout
    Dado que el usuario abre QA Help Desk
    Cuando ingresa usuario "admin" y contrasena "admin123"
    Y hace clic en iniciar sesion
    Entonces deberia ver el Dashboard
    Y el nombre del usuario deberia ser "Ana Martínez"
    Y el rol deberia ser "Administrador"
    Cuando el usuario hace clic en cerrar sesion
    Entonces deberia ver el formulario de login
    Cuando ingresa usuario "soporte" y contrasena "soporte123"
    Y hace clic en iniciar sesion
    Entonces deberia ver el Dashboard
    Y el nombre del usuario deberia ser "Carlos López"
    Y el rol deberia ser "Soporte"
