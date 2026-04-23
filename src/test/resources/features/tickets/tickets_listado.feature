# language: es
Característica: Gestion de tickets en QA Help Desk
  Como equipo de QA
  Quiero validar la seccion de tickets del sistema
  Para asegurar que la navegacion y los elementos funcionan correctamente

  # ===================================================================
  # Reto 6 — Mapear una nueva seccion de QA Help Desk
  # Seccion: Tickets (listado, busqueda, filtros)
  # ===================================================================

  Antecedentes:
    Dado que el usuario abre QA Help Desk
    Cuando ingresa usuario "admin" y contrasena "admin123"
    Y hace clic en iniciar sesion
    Entonces deberia ver el Dashboard

  Escenario: Navegar a la seccion de tickets desde el Dashboard
    Cuando el usuario navega a la seccion de tickets
    Entonces deberia ver la pagina de tickets
    Y el campo de busqueda deberia estar visible
    Y los filtros deberian estar visibles

  Escenario: La seccion de tickets muestra el contador de tickets
    Cuando el usuario navega a la seccion de tickets
    Entonces deberia ver la pagina de tickets
    Y el contador de tickets deberia ser visible
