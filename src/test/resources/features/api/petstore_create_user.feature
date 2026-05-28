# language: es
# encoding: UTF-8

Característica: Crear usuario en Petstore vía API
  Como consumidor del API de Petstore
  Quiero crear un usuario
  Para validar el endpoint de creación

  @petstore_api
  Escenario: Crear usuario exitosamente
    Dado que el actor puede llamar a la API de Petstore
    Cuando crea un usuario con datos válidos
    Entonces la respuesta debe tener el código 200
