README: Ejecutar pruebas UI - SauceDemo

1) Requisitos previos
- JDK 17 instalado.
- Gradle wrapper incluido (usar ./gradlew o .\gradlew.bat en Windows).
- Navegador instalado (Firefox por defecto en este proyecto). Chrome/Edge opcional.
- Conexión a internet para descargar drivers/dependencias si es la primera ejecución.

2) Archivos importantes de configuración
- `serenity.properties`:
  - webdriver.base.url=https://www.saucedemo.com
  - sauceDemo.username=standard_user
  - sauceDemo.password=secret_sauce
- Asegúrate de no dejar comentarios en la misma línea de las propiedades activas.

3) Ejecutar todas las pruebas
En PowerShell (desde la raíz del proyecto):
.\gradlew.bat test

4) Ejecutar sólo las pruebas UI (TestRunner)
.\gradlew.bat test --tests com.saucedemo.runners.TestRunner

5) Ejecutar un feature o escenario específico
- Ejecutar solo el feature `shopping.feature`:
.\gradlew.bat test -Dcucumber.options="src/test/resources/features/ui/shopping.feature"

- Ejecutar por tags (ej. @checkout):
.\gradlew.bat test -Dcucumber.filter.tags="@checkout"

- Ejecutar un Scenario Outline (ej. por línea de feature):
Puedes usar `-Dcucumber.options` con `--name` o ejecutar por tag si el escenario tiene tags.

6) Abrir reportes de Serenity
Después de la ejecución, abre:
target/site/serenity/index.html
o
target/site/serenity/serenity-summary.html
