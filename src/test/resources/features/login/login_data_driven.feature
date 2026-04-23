# language: es
Característica: Login en QA Help Desk con diferentes usuarios
  Como equipo de QA
  Quiero validar el login con diferentes combinaciones de credenciales
  Para asegurar que cada tipo de usuario recibe la respuesta correcta

  # ===================================================================
  # Data-Driven Testing con Esquema del escenario + Ejemplos
  # UN solo escenario se ejecuta MULTIPLES veces con datos diferentes
  # ===================================================================

  # --- LOGIN EXITOSO CON DIFERENTES ROLES ---

  Esquema del escenario: Login exitoso con usuario <rol>
    Dado que el usuario abre QA Help Desk
    Cuando ingresa usuario "<usuario>" y contrasena "<contrasena>"
    Y hace clic en iniciar sesion
    Entonces deberia ver el Dashboard
    Y el nombre del usuario deberia ser "<nombre>"
    Y el rol deberia ser "<rol>"

    Ejemplos: Usuarios con acceso
      | usuario  | contrasena  | nombre           | rol            |
      | admin    | admin123    | Ana Martínez     | Administrador  |
      | soporte  | soporte123  | Carlos López     | Soporte        |
      | usuario  | usuario123  | María García     | Usuario        |

  # --- LOGIN FALLIDO CON DIFERENTES ERRORES ---

  Esquema del escenario: Login fallido muestra mensaje de error "<tipo_error>"
    Dado que el usuario abre QA Help Desk
    Cuando ingresa usuario "<usuario>" y contrasena "<contrasena>"
    Y hace clic en iniciar sesion
    Entonces deberia ver un mensaje de error que contiene "<mensaje_error>"

    Ejemplos: Credenciales incorrectas
      | usuario       | contrasena   | tipo_error     | mensaje_error                     |
      | admin         | incorrecta   | clave_mal      | Usuario o contraseña incorrectos  |
      | inexistente   | abc123       | no_existe      | Usuario o contraseña incorrectos  |

    Ejemplos: Cuentas con restricciones
      | usuario    | contrasena    | tipo_error  | mensaje_error                  |
      | bloqueado  | bloqueado123  | bloqueado   | cuenta ha sido bloqueada       |
      | error      | error123      | error_500   | Error inesperado del servidor  |

  # --- VERIFICAR METRICAS DEL DASHBOARD ---

  Escenario: El dashboard muestra metricas tras login exitoso
    Dado que el usuario abre QA Help Desk
    Cuando ingresa usuario "admin" y contrasena "admin123"
    Y hace clic en iniciar sesion
    Entonces deberia ver el Dashboard
    Y las metricas deberian mostrar valores mayores o iguales a 0
    Y la tabla de tickets recientes deberia ser visible

  # --- VERIFICAR PAGINA DE LOGIN ---

  Escenario: La pagina de login muestra el titulo correcto
    Dado que el usuario abre QA Help Desk
    Entonces deberia ver el titulo "QA Help Desk"
