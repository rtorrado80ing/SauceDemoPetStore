INSTRUCCIONES DE EJECUCION
PROYECTO: SauceDemo + Petstore Test Automation

Framework utilizado:
Java 17, Gradle, Serenity BDD, Cucumber, Screenplay, Selenium WebDriver y Rest Assured.

REQUISITOS

1. Tener instalado JDK 17.
2. Tener conexion a internet.
3. Tener navegador Firefox instalado para las pruebas Front/UI.
4. Ejecutar los comandos desde la raiz del proyecto:

   F:\Documentos\Automatizacion-Performance\Devsu\Workspace\SauceDemo

CONFIGURACION

La configuracion principal se encuentra en:

serenity.properties

Variables relevantes:

webdriver.base.url=https://www.saucedemo.com
sauceDemo.username=standard_user
sauceDemo.password=secret_sauce
BASE_URL=https://petstore.swagger.io/v2

EJERCICIO 1 - AUTOMATIZACION E2E FRONT/UI

Objetivo:
Automatizar un flujo de compra en https://www.saucedemo.com.

Flujo cubierto:

1. Autenticarse con usuario standard_user y password secret_sauce.
2. Agregar dos productos al carrito.
3. Visualizar el carrito.
4. Completar el formulario de compra.
5. Finalizar la compra.
6. Validar la confirmacion "Thank you for your order".

Feature:

src/test/resources/features/ui/shopping.feature

Runner:

src/test/java/com/saucedemo/runners/TestRunner.java

Comando para ejecutar solo el flujo E2E de compra:

.\gradlew.bat test --tests com.saucedemo.runners.TestRunner "-Dcucumber.filter.tags=@checkout"

Comando para ejecutar los escenarios Front/UI configurados en el runner:

.\gradlew.bat clean test --tests com.saucedemo.runners.TestRunner

EJERCICIO 2 - AUTOMATIZACION DE API PETSTORE

Objetivo:
Automatizar pruebas REST sobre https://petstore.swagger.io para el recurso pet.

Flujo cubierto:

1. Anadir una mascota a la tienda con POST /pet.
2. Consultar la mascota ingresada por ID con GET /pet/{id}.
3. Actualizar el nombre de la mascota y el estatus a sold con PUT /pet.
4. Consultar la mascota modificada por estatus con GET /pet/findByStatus?status=sold.

Feature:

src/test/resources/features/api/petstore_pet_crud.feature

Runner:

src/test/java/com/saucedemo/runners/ApiTestRunner.java

Comando para ejecutar solo el ejercicio API Petstore:

.\gradlew.bat test --tests com.saucedemo.runners.ApiTestRunner "-Dcucumber.filter.tags=@petstore_pet_crud"

EJECUCION DE FRONT/UI Y API

Para ejecutar ambos runners:

.\gradlew.bat clean test --tests "*Runner"

Tambien se puede ejecutar:

.\gradlew.bat clean test

REPORTES

Al finalizar la ejecucion, Serenity genera reportes en:

target/site/serenity/index.html
target/site/serenity/serenity-summary.html

Gradle genera reporte adicional en:

build/reports/tests/test/index.html

RESULTADO ESPERADO

La ejecucion correcta debe finalizar con:

BUILD SUCCESSFUL

VALIDACION REALIZADA

Se verificaron los dos ejercicios con estos comandos:

.\gradlew.bat test --tests com.saucedemo.runners.TestRunner "-Dcucumber.filter.tags=@checkout"
.\gradlew.bat test --tests com.saucedemo.runners.ApiTestRunner "-Dcucumber.filter.tags=@petstore_pet_crud"

Ambas ejecuciones finalizaron exitosamente.
