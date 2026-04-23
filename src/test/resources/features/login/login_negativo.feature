# language: es
Característica: Suite negativa exhaustiva de login en QA Help Desk
  Como equipo de QA
  Quiero validar los casos de frontera del formulario de login
  Para asegurar que la aplicacion maneja correctamente entradas invalidas

  # ===================================================================
  # Reto 3 — Suite negativa exhaustiva
  #
  # Comportamiento observado:
  # | Caso                  | Usuario    | Contrasena  | Resultado real                           |
  # | Ambos vacios          | (vacio)    | (vacio)     | HTML5 required: formulario no se envia   |
  # | Solo usuario vacio    | (vacio)    | admin123    | HTML5 required: formulario no se envia   |
  # | Solo contrasena vacia | admin      | (vacio)     | HTML5 required: formulario no se envia   |
  # | Espacios en blanco    | "   "      | "   "       | Mensaje: Usuario o contrasena incorrectos|
  # | Mayusculas en usuario | ADMIN      | admin123    | Mensaje: Usuario o contrasena incorrectos|
  # | Espacios alrededor    | " admin "  | admin123    | Login exitoso — la app hace trim()       |
  # ===================================================================

  Antecedentes:
    Dado que el usuario abre QA Help Desk

  # --- CAMPOS VACIOS (HTML5 required impide el envio) ---

  Esquema del escenario: Campos vacios no permiten login - <caso>
    Cuando ingresa usuario "<usuario>" y contrasena "<contrasena>"
    Y hace clic en iniciar sesion
    Entonces deberia permanecer en la pagina de login

    Ejemplos: Campos vacios
      | caso                    | usuario  | contrasena |
      | ambos vacios            |          |            |
      | solo usuario vacio      |          | admin123   |
      | solo contrasena vacia   | admin    |            |

  # --- CREDENCIALES INCORRECTAS ---

  Esquema del escenario: Login con credenciales invalidas - <caso>
    Cuando ingresa usuario "<usuario>" y contrasena "<contrasena>"
    Y hace clic en iniciar sesion
    Entonces deberia ver un mensaje de error que contiene "<mensaje_error>"

    Ejemplos: Formato invalido o credenciales incorrectas
      | caso                     | usuario                        | contrasena  | mensaje_error                     |
      | mayusculas en usuario    | ADMIN                          | admin123    | Usuario o contraseña incorrectos  |
      | contrasena incorrecta    | admin                          | ADMIN123    | Usuario o contraseña incorrectos  |
      | usuario muy largo        | adminadminadminadminadminadmin | admin123    | Usuario o contraseña incorrectos  |
      | caracteres especiales    | admin<>!@#                     | admin123    | Usuario o contraseña incorrectos  |
      | usuario inexistente      | noexisto                       | pass123     | Usuario o contraseña incorrectos  |
