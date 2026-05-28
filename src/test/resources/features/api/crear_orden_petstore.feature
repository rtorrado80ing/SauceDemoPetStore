# language: es
# encoding: UTF-8

@create_user_petstore
Característica: Crear orden de mascota en Petstore

  Como QA tester
  Quiero enviar los datos de una orden
  Para verificar que se cree correctamente

  Escenario: Crear orden exitosamente
    Dado que el actor quiere crear una orden en Petstore
    Cuando envía los datos de la orden correctamente
    Entonces la respuesta debe ser exitosa con código 200
