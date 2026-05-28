# SauceDemo + Petstore Test Automation

Proyecto de automatización de pruebas funcionales para **Front/UI** y **API**, construido con **Java**, **Gradle**, **Serenity BDD**, **Cucumber**, **Screenplay**, **Selenium** y **Rest Assured**.

Incluye:

- Pruebas **Front/UI** sobre [SauceDemo](https://www.saucedemo.com)
- Pruebas **API** sobre [Swagger Petstore](https://petstore.swagger.io)
- Reportes HTML generados con Serenity BDD

## Descarga del repositorio

Para descargar el proyecto desde GitHub:

```powershell
git clone https://github.com/rtorrado80ing/SauceDemoPetStore.git
cd SauceDemoPetStore
```

## Tecnologías

- Java 17
- Gradle Wrapper
- Serenity BDD 4.2.34
- Cucumber 7.14.0
- Selenium 4.23.0
- Rest Assured 5.4.0
- JUnit 4.13.2
- Patrón Screenplay

## Estructura del proyecto

```text
src/test/
├── java/com/saucedemo/
│   ├── endpoints/              # Rutas de servicios API
│   ├── entities/               # Cuerpos JSON para requests API
│   ├── interactions/           # Interacciones reutilizables UI
│   ├── pages/                  # Page Objects / Targets UI
│   ├── questions/              # Validaciones Screenplay
│   ├── runners/                # Runners Cucumber + Serenity
│   │   ├── TestRunner.java     # Runner Front/UI
│   │   └── ApiTestRunner.java  # Runner API
│   ├── stepdefinitions/
│   │   ├── ui/                 # Steps para SauceDemo
│   │   └── api/                # Steps para Petstore
│   ├── tasks/
│   │   ├── ui/                 # Tareas Screenplay UI
│   │   └── api/                # Tareas Screenplay API
│   └── utils/                  # Utilidades del framework
└── resources/
    ├── drivers/                # Drivers locales si se requieren
    └── features/
        ├── ui/                 # Features Front/UI
        └── api/                # Features API
```

## Requisitos

- JDK 17 instalado.
- Conexión a internet para descargar dependencias y consumir Petstore.
- Navegador instalado para pruebas Front/UI. Por defecto se usa Firefox.
- Usar el wrapper incluido en el proyecto: `gradlew.bat` en Windows.

## Configuración

La configuración principal está en `serenity.properties`.

```properties
webdriver.driver=firefox
webdriver.autodownload=true
webdriver.base.url=https://www.saucedemo.com
sauceDemo.username=standard_user
sauceDemo.password=secret_sauce
BASE_URL=https://petstore.swagger.io/v2
```

No agregues comentarios en la misma línea de una propiedad activa de Serenity. Por ejemplo, evita:

```properties
webdriver.driver=firefox # comentario
```

## Escenarios Cubiertos

### Front/UI - SauceDemo

- Login exitoso.
- Login inválido.
- Agregar producto al carrito.
- Validar productos disponibles.
- Flujo E2E de compra con dos productos.

Archivos principales:

- `src/test/resources/features/ui/login.feature`
- `src/test/resources/features/ui/shopping.feature`
- `src/test/java/com/saucedemo/runners/TestRunner.java`

Nota: actualmente `TestRunner.java` tiene configurado el tag `@shopping`, por lo que al ejecutar este runner se ejecutan los escenarios de compras etiquetados con `@shopping`.

### API - Swagger Petstore

- Crear usuario.
- Crear orden.
- Consultar mascotas disponibles.
- Logout de usuario.
- Añadir mascota a la tienda.
- Consultar mascota por ID.
- Actualizar nombre y estatus de mascota a `sold`.
- Consultar mascota modificada por estatus `sold`.

Archivos principales:

- `src/test/resources/features/api/petstore_create_user.feature`
- `src/test/resources/features/api/crear_orden_petstore.feature`
- `src/test/resources/features/api/find_available_pets.feature`
- `src/test/resources/features/api/logout_user_petstore.feature`
- `src/test/resources/features/api/petstore_pet_crud.feature`
- `src/test/java/com/saucedemo/runners/ApiTestRunner.java`

## Ejecución

Todos los comandos deben ejecutarse desde la raíz del proyecto:

```powershell
  /SauceDemo
```

### Ejecutar solo Front/UI

```powershell
.\gradlew.bat clean test --tests com.saucedemo.runners.TestRunner
```

Este comando ejecuta el runner Front/UI `TestRunner.java`.

### Ejecutar solo API

```powershell
.\gradlew.bat clean test --tests com.saucedemo.runners.ApiTestRunner
```

Este comando ejecuta el runner API `ApiTestRunner.java` y toma los escenarios ubicados en `src/test/resources/features/api`.

### Ejecutar Front/UI y API

```powershell
.\gradlew.bat clean test --tests "*Runner"
```

Este comando ejecuta ambos runners:

- `com.saucedemo.runners.TestRunner`
- `com.saucedemo.runners.ApiTestRunner`

También se puede ejecutar:

```powershell
.\gradlew.bat clean test
```

## Ejecución Por Tags

Para ejecutar escenarios específicos se puede usar `cucumber.filter.tags`.

En PowerShell, el argumento `-D` debe ir entre comillas para evitar que Gradle lo interprete como una tarea:

```powershell
.\gradlew.bat test --tests com.saucedemo.runners.ApiTestRunner "-Dcucumber.filter.tags=@petstore_pet_crud"
```

Ejemplos útiles:

```powershell
# Ejecutar smoke Front/UI
.\gradlew.bat test --tests com.saucedemo.runners.TestRunner "-Dcucumber.filter.tags=@smoke"

# Ejecutar flujo completo de mascota en Petstore
.\gradlew.bat test --tests com.saucedemo.runners.ApiTestRunner "-Dcucumber.filter.tags=@petstore_pet_crud"

# Ejecutar escenarios de compras
.\gradlew.bat test --tests com.saucedemo.runners.TestRunner "-Dcucumber.filter.tags=@shopping"
```

## Reportes

Después de cada ejecución, Serenity genera los reportes en:

```text
target/site/serenity/index.html
target/site/serenity/serenity-summary.html
```

También se generan reportes de Gradle en:

```text
build/reports/tests/test/index.html
```

## Pipeline Azure DevOps

El proyecto incluye el archivo:

```text
azure-pipelines.yml
```

El pipeline ejecuta pruebas con Gradle, comprime la carpeta `target` y publica los reportes como artefacto.

## Comandos Útiles

```powershell
# Limpiar y ejecutar todo
.\gradlew.bat clean test

# Ejecutar solo Front/UI
.\gradlew.bat clean test --tests com.saucedemo.runners.TestRunner

# Ejecutar solo API
.\gradlew.bat clean test --tests com.saucedemo.runners.ApiTestRunner

# Ejecutar Front/UI y API
.\gradlew.bat clean test --tests "*Runner"

# Re-ejecutar sin cache de tareas
.\gradlew.bat test --rerun-tasks

# Ver advertencias completas de Gradle
.\gradlew.bat test --warning-mode all
```

## Conclusión

El proyecto permite ejecutar pruebas Front/UI y API de forma separada o conjunta, manteniendo una estructura basada en Screenplay. La separación por runners, features, tasks, questions y entidades facilita el mantenimiento, la trazabilidad de entradas y salidas, y la generación de evidencia en los reportes Serenity.
