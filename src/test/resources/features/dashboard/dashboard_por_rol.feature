# language: es
Característica: Validacion de roles y permisos en el Dashboard
  Como equipo de QA
  Quiero verificar que cada rol ve los elementos correspondientes en el Dashboard
  Para asegurar que la informacion mostrada es correcta segun el usuario

  # ===================================================================
  # Reto 5 — Roles y permisos
  #
  # Observacion: El dashboard muestra los mismos elementos para todos
  # los roles. La diferencia esta en el nombre y rol mostrados en el sidebar.
  # Todos los roles ven: metricas, tabla de tickets, graficos por categoria
  # y prioridad, y la navegacion completa (Dashboard, Tickets, Crear Ticket).
  # ===================================================================

  Esquema del escenario: El usuario <usuario> con rol <rol> ve el dashboard correctamente
    Dado que el usuario abre QA Help Desk
    Cuando ingresa usuario "<usuario>" y contrasena "<contrasena>"
    Y hace clic en iniciar sesion
    Entonces deberia ver el Dashboard
    Y el nombre del usuario deberia ser "<nombre>"
    Y el rol deberia ser "<rol>"
    Y las metricas deberian ser visibles
    Y la tabla de tickets recientes deberia ser visible
    Y la navegacion de tickets deberia estar disponible

    Ejemplos: Verificacion por rol
      | usuario  | contrasena  | nombre           | rol            |
      | admin    | admin123    | Ana Martínez     | Administrador  |
      | soporte  | soporte123  | Carlos López     | Soporte        |
      | usuario  | usuario123  | María García     | Usuario        |
