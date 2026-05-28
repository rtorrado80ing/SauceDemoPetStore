INSTRUCCIONES DE EJECUCION - EJERCICIO PETSTORE

Proyecto: SauceDemo + Petstore Test Automation
Framework: Java + Gradle + Serenity BDD + Cucumber + Screenplay + Rest Assured

1. Requisitos previos

   - Tener instalado JDK 17.
   - Tener conexion a internet, ya que la prueba consume la API publica:
     https://petstore.swagger.io/v2
   - Usar el Gradle Wrapper incluido en el proyecto:
     gradlew.bat para Windows.

2. Ubicarse en la carpeta raiz del proyecto
   En PowerShell ejecutar:
   cd F:\Documentos\Automatizacion-Performance\Devsu\Workspace\SauceDemo

3. Verificar la configuracion base
   El archivo serenity.properties debe contener la URL de Petstore:
   BASE_URL=https://petstore.swagger.io/v2

4. Ejecutar solo el ejercicio de mascotas Petstore
   En PowerShell ejecutar:
   .\gradlew.bat test --tests com.saucedemo.runners.ApiTestRunner "-Dcucumber.filter.tags=@petstore_pet_crud"

5. Flujo que ejecuta la prueba
   El escenario automatizado realiza los siguientes pasos:
   - Anade una mascota a la tienda usando POST /pet.
   - Consulta la mascota ingresada por ID usando GET /pet/{id}.
   - Actualiza el nombre de la mascota y cambia su estatus a sold usando PUT /pet.
   - Consulta mascotas por estatus sold usando GET /pet/findByStatus?status=sold.
   - Valida que la mascota modificada aparezca dentro del resultado de busqueda.

6. Archivos principales del ejercicio
   Feature:
   src/test/resources/features/api/petstore_pet_crud.feature
   Step Definitions:
   src/test/java/com/saucedemo/stepdefinitions/api/MascotaPetstoreStepDefinitions.java
   Tasks Screenplay:
   src/test/java/com/saucedemo/tasks/api/AddPetTask.java
   src/test/java/com/saucedemo/tasks/api/FindPetByIdTask.java
   src/test/java/com/saucedemo/tasks/api/UpdatePetTask.java
   src/test/java/com/saucedemo/tasks/api/FindPetsByStatusTask.java
   Entidad del request:
   src/test/java/com/saucedemo/entities/PetEntity.java
   Endpoints:
   src/test/java/com/saucedemo/endpoints/PetstoreEndpoints.java

7. Reportes
   Al finalizar la ejecucion, Serenity genera los reportes en:
   target/site/serenity/index.html
   target/site/serenity/serenity-summary.html

8. Resultado esperado

   La ejecucion debe finalizar con:
   BUILD SUCCESSFUL
   Y el escenario @petstore_pet_crud debe quedar en estado exitoso.
