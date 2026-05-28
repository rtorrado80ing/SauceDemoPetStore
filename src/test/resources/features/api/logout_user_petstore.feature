# language: es
# encoding: UTF-8

@logout_user_petstore
Característica: Cerrar sesión de usuario en Petstore
  Como QA Tester   Quiero cerrar la sesión de un usuario en la API
  Para verificar el endpoint de logout

Escenario: Logout exitoso
  Dado que el actor está autenticado en la API de Petstore
  Cuando solicita cerrar sesión
  Entonces la respuesta del cierre debe tener código 200
