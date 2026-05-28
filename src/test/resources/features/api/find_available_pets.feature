# language: es
# encoding: UTF-8

@petstore_api2
Característica: Consultar mascotas disponibles por estado
            Como QA Tester
            Quiero consultar las mascotas con estado "available"
            Para verificar que el servicio responde correctamente
Escenario: Obtener mascotas disponibles
  Dado que el actor esta autorizado para consultar mascotas disponibles
  Cuando consulta las mascotas con estado available
  Entonces la respuesta de mascotas debe tener código 200
