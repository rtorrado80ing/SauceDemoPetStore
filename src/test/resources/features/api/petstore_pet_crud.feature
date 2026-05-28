# language: es
# encoding: UTF-8

@petstore_pet_crud
Característica: Gestionar mascotas en Petstore
  Como QA tester
  Quiero crear, consultar, actualizar y filtrar mascotas
  Para validar el ciclo basico del recurso pet

  Esquema del escenario: Crear una mascota, consultarla, actualizarla y buscarla por estatus vendido
    Dado que el actor prepara una mascota con id <id>, nombre "<nombre>" y estatus "<estado>"
    Cuando anade la mascota a la tienda
    Entonces la mascota debe quedar registrada con codigo <codigoRegistro>
    Cuando consulta la mascota ingresada por id
    Entonces la respuesta debe corresponder a la mascota ingresada
    Cuando actualiza el nombre de la mascota a "<actualizaNombre>" y el estatus a "<actualizaEstado>"
    Entonces la mascota debe quedar modificada con codigo <codigoModificacion>
    Cuando consulta la mascota modificada por estatus
    Entonces la busqueda por estatus debe incluir la mascota modificada

    Ejemplos:
      | id      | nombre      | estado    | codigoRegistro | actualizaNombre     | actualizaEstado | codigoModificacion |
      | 9270527 | Firulais QA | available | 200            | Firulais QA vendido | sold            | 200                |
