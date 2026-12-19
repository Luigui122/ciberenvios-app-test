# CiberEnvíos - Pruebas con Appium

Proyecto base para automatizar la app [CiberEnvíos](https://github.com/cibertec-courses/ciberenvios-app) con Serenity, Screenplay y Cucumber. Contiene la configuración, las dependencias y los escenarios automatizados para validar las funcionalidades principales de la aplicación móvil.

## Antes de correrlo

Se necesita JDK 21, Maven, Appium con el driver `uiautomator2` y un emulador encendido con Android 8 o superior. El APK ya está en `src/test/resources/apps`, no hay que instalarlo a mano.

Revisa el nombre de tu emulador:

```bash
adb devices
```

Si no es `emulator-5554`, cambia `deviceName` en `serenity.conf`.

## Ejecución

En una terminal deja corriendo el servidor:

```bash
appium
```

Y en otra, desde la carpeta del proyecto:

```bash
mvn clean verify
```

Para ejecutar un solo grupo de pruebas, utiliza las etiquetas de Cucumber:

```bash
mvn clean verify "-Dcucumber.filter.tags=@inicio"
```

El reporte queda en `target/site/serenity/index.html`.

## Preguntas desarrolladas y pruebas automatizadas

### Pregunta 1: Inicio de sesión

Se automatizó el ingreso a la aplicación CiberEnvíos mediante Appium y el patrón Screenplay.

Se implementó el escenario de inicio de sesión para comprobar que el usuario pueda ingresar a la aplicación y acceder a su pantalla principal.

- Etiqueta: `@inicio`.
- Funcionalidad: ingreso a la aplicación.
- Objetivo: verificar el acceso inicial y la navegación hacia la pantalla principal.

### Pregunta 2: Registro y rastreo de envíos

Se automatizó el registro de un envío y la verificación de su constancia. También se implementó el rastreo utilizando el código generado por la aplicación.

El escenario contempla:

1. Ingresar a CiberEnvíos.
2. Registrar un envío con los datos solicitados.
3. Verificar la constancia y el importe de `S/ 33.30`.
4. Recuperar y utilizar el código del envío.
5. Rastrear el envío registrado.
6. Verificar el estado `Registrado`.
7. Comprobar el código y la información del detalle, incluido el mapa de la ruta.

- Archivo: `envios.feature`.
- Etiqueta principal: `@envios`.
- Clases principales: `RegistrarEnvio`, `RastrearEnvio`, `DetallePage`, `Detalle` y `EnviosStepDefinitions`.

Para ejecutar esta pregunta:

```bash
mvn clean verify "-Dcucumber.filter.tags=@envios"
```

La ejecución fue validada con `BUILD SUCCESS`, sin pruebas fallidas ni errores.

### Pregunta 3: Anulación de envíos

Se automatizó la anulación de envíos desde la pantalla de detalle, comprobando tanto la anulación exitosa como las restricciones del sistema.

Archivo: `anulacion.feature`.

Etiqueta principal: `@anulacion`.

**Escenario 1: Anulación exitosa**

- Registrar un envío reutilizando la Task de la Pregunta 2.
- Verificar la constancia.
- Rastrear el envío mediante su código.
- Comprobar que el estado inicial sea `Registrado`.
- Seleccionar la opción para anular el envío.
- Aceptar el diálogo de confirmación.
- Verificar que el estado cambie a `Anulado`.

Etiqueta: `@anulacion_exitosa`.

**Escenario 2: Anulación restringida**

Se implementó un Scenario Outline con tres ejemplos para comprobar que el sistema no permita anular envíos que no cumplen las condiciones:

| Código | Mensaje esperado |
|---|---|
| `ENV-204518` | Solo se puede anular un envío registrado |
| `ENV-198342` | Solo se puede anular un envío registrado |
| `ENV-201877` | El envío ya está anulado |

En cada caso se verifica que el estado del envío se mantenga sin cambios después del intento de anulación.

Etiqueta: `@anulacion_restringida`.

**Clases principales implementadas:**

- `AnularEnvio`: realiza la anulación del envío.
- `IntentarAnularEnvio`: intenta anular un envío sin aceptar un diálogo de confirmación.
- `AceptarAnulacion`: interactúa con el diálogo de confirmación.
- `MensajeAnulacion`: obtiene el mensaje mostrado por la aplicación.
- `EstadoInicial`: permite recuperar el estado inicial almacenado por el actor.
- `DetallePage`: contiene los localizadores de los elementos de la pantalla de detalle.
- `AnulacionStepDefinitions`: implementa los pasos de los escenarios.

Para ejecutar toda la Pregunta 3:

```bash
mvn clean verify "-Dcucumber.filter.tags=@anulacion"
```

La ejecución final fue validada con los siguientes resultados:

- 4 escenarios ejecutados.
- 4 escenarios aprobados.
- 0 escenarios fallidos.
- 0 errores.
- `BUILD SUCCESS`.

## Estructura

Todo está en `src/test/java`, en el paquete `pe.edu.cibertec.ciberenvios.screenplay`:

| Paquete | Contenido |
|---|---|
| `ui` | Localizadores de cada pantalla |
| `tasks` | Acciones que realiza el actor, como registrar, rastrear y anular envíos |
| `interactions` | Interacciones reutilizables, como `OcultarTeclado` y `AceptarAnulacion` |
| `questions` | Información que el actor obtiene de la pantalla |
| `stepdefinitions` | Hooks y pasos de los archivos feature |
| `runners` | `CucumberTestSuite` |

Los archivos feature van en `src/test/resources/features`.

Los ids de las pantallas, los usuarios y los mensajes están en el README de la app. Appium borra los datos de la app al empezar cada escenario, así que siempre se parte del login con los envíos de prueba.

## Si algo falla

| Problema | Qué revisar |
|---|---|
| `Connection refused` en el puerto 4723 | El servidor de Appium no está corriendo |
| `Could not find a connected Android device` | El emulador está apagado o no sale en `adb devices` |
| `ANDROID_HOME` no encontrado | Falta la variable de entorno con la ruta del SDK |
| `Undefined step` | El texto del paso no es igual al de la anotación |
| No encuentra un elemento de la pantalla | Revisar el identificador utilizado en la clase `ui` |
| Falla la anulación de un envío | Verificar el botón de anulación, el diálogo de confirmación y el estado esperado |

## Resumen de ejecución por pregunta

| Pregunta | Funcionalidad | Etiqueta | Estado |
|---|---|---|---|
| 1 | Inicio de sesión | `@inicio` | Automatizada |
| 2 | Registro y rastreo de envíos | `@envios` | BUILD SUCCESS |
| 3 | Anulación de envíos | `@anulacion` | 4 aprobados, 0 fallidos |

Para ejecutar todas las pruebas automatizadas del proyecto:

```bash
mvn clean verify
```

El reporte general de Serenity se genera en:

```text
target/site/serenity/index.html
```