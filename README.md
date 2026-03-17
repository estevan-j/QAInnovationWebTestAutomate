# QA Innovation Lab Web

Proyecto de automatizacion web con Selenium WebDriver y Cucumber (BDD) en Java, aplicando el patron de diseno Page Object Model (POM).

## Arquitectura

```
Feature (.feature)  -->  StepDefinition  -->  Steps  -->  Pages
```

- **Feature**: Escenarios escritos en Gherkin (espanol) que describen el comportamiento esperado.
- **StepDefinition**: Orquesta los Steps, gestiona el WebDriver y ejecuta las validaciones (assertions).
- **Steps**: Contiene la logica de interaccion con la pagina (clicks, waits, extraccion de datos).
- **Pages**: Define los locators (selectores CSS) de cada pagina. No contiene logica.

## Estructura del proyecto

```
src/test/java/com/nttdata/
  core/
    DriverManager.java          # Configuracion del WebDriver, @Before/@After, utilidades
  page/
    LoginPage.java              # Locators de la pagina de login
    HomePage.java               # Locators del home (categorias)
    CategoryPage.java           # Locators de subcategorias
    ProductsPage.java           # Locators del listado de productos
    ProductDetailPage.java      # Locators del detalle del producto
    CartModalPage.java          # Locators del popup/modal del carrito
    CartPage.java               # Locators de la pagina del carrito
  steps/
    LoginSteps.java             # Acciones de login
    HomeSteps.java              # Seleccion de categoria
    CategorySteps.java          # Seleccion de subcategoria
    ProductsSteps.java          # Click sobre producto
    ProductDetailSteps.java     # Cantidad, agregar al carrito, obtener datos
    CartModalSteps.java         # Obtener datos del popup
    CartSteps.java              # Obtener datos del carrito
  stepsdefinitions/
    ProductoPrecioStepdefs.java # Orquestacion y validaciones del escenario
  runner/
    RunnerTest.java             # Runner de Cucumber con JUnit 4

src/test/resources/features/
  compra_producto_validacion.feature  # Escenarios de prueba
```

## Escenarios de prueba

El feature contiene 3 escenarios parametrizados:

| # | Email | Contrasena | Categoria | Resultado esperado |
|---|-------|------------|-----------|-------------------|
| 1 | test@e2e.com | Testing90#### | Clothes | Pasa correctamente - flujo completo |
| 2 | bad@user.com | wrongpass | Clothes | Falla en login - credenciales invalidas |
| 3 | test@e2e.com | Testing90#### | Autos | Falla en navegacion - categoria inexistente |

### Flujo del escenario exitoso (escenario 1)

1. Navegar a la tienda e iniciar sesion
2. Seleccionar categoria "Clothes" y subcategoria "Men"
3. Seleccionar el primer producto y agregar 2 unidades al carrito
4. Validar nombre del producto en el popup
5. Validar monto total (precio x cantidad + envio) en el popup
6. Proceder al checkout
7. Validar titulo de la pagina del carrito
8. Validar calculo de precios en el carrito

## Requisitos previos

- Java JDK 17
- Maven
- Google Chrome instalado
- ChromeDriver compatible con la version de Chrome instalada, ubicado en `drivers/chromedriver.exe` (Windows) o `drivers/chromedriver` (Mac)

## Ejecucion

### Ejecutar los tests y generar reporte

```bash
mvn clean verify -fn
```

El flag `-fn` (fail-never) permite que los 3 escenarios se ejecuten aunque alguno falle.

### Reportes generados

- **HTML basico**: `target/cucumber/cucumber-report.html`
- **Reporte detallado**: `target/cucumber-reports/overview-features.html`
- **JSON**: `target/cucumber/cucumber.json`

Para exportar a PDF: abrir el reporte HTML en el navegador y usar Ctrl+P > Guardar como PDF.

## Tecnologias

- Java 17
- Selenium WebDriver 4.8.0
- Cucumber 7.3.4
- JUnit 4.13.1
- Maven
- Cucumber Reporting (masterthought) 5.7.5
