
# Proyecto de Pruebas Automatizadas con Karate - Demoblaze

Este proyecto contiene pruebas automatizadas para validar la API de **Demoblaze**, específicamente las funcionalidades de **registro (signup)** y **login**.

---

## Autor
**Robinson Barbecho**

---

## Descripción

La API de Demoblaze expone los siguientes endpoints:

- **Signup**: https://api.demoblaze.com/signup  
- **Login**: https://api.demoblaze.com/login  

Las pruebas implementadas con **Karate DSL** y **JUnit 5** validan los siguientes casos:

1. **Crear un nuevo usuario en signup**  
2. **Intentar crear un usuario ya existente**  
3. **Usuario y password correcto en login**  
4. **Usuario y password incorrecto en login**  

Cada prueba captura tanto las **entradas (request)** como las **salidas (response)**, verificando que la API responda de acuerdo a lo esperado.

---

## Requisitos previos

- **IntelliJ IDEA** (se recomienda la versión Community o Ultimate).  
- **Java 21 o superior** instalado y configurado en el sistema.  
- Proyecto configurado con **Maven** (ya incluido en IntelliJ como Bundled).  

---

## Estructura del proyecto

```
src
 ├── test
 │    ├── java
 │    │    └── com
 │    │         └── demoblaze
 │    │              └── DemoblazeTest.java   # Runner con JUnit 5
 │    └── resources
 │         └── com
 │              └── demoblaze
 │                   └── signup_login.feature # Escenarios de prueba en Karate
 └── pom.xml                                  # Configuración Maven
```

---

## Ejecución de pruebas

### Desde IntelliJ IDEA

1. Abre el proyecto en IntelliJ.  
2. En el panel lateral izquierdo, despliega la pestaña **Maven**.  
3. Dentro de **Lifecycle**, haz doble clic en **`test`**.  
4. IntelliJ ejecutará los escenarios de Karate mediante Maven y mostrará los resultados en la consola.  

### Reportes

- Tras la ejecución, se genera un reporte en:  
  ```
  target/karate-reports/karate-summary.html
  ```

- Puedes abrir este archivo en tu navegador para ver un reporte gráfico con el detalle de cada request/response.

---

## Evidencias de cumplimiento

- Los 4 casos solicitados fueron automatizados y verificados exitosamente.  
- El reporte confirma **3 escenarios ejecutados, 0 fallidos** (unión de login correcto e incorrecto en un mismo escenario parametrizado).  
- Los mensajes de error de la API son claros y consistentes, aunque siempre retorna código HTTP 200, incluso en errores.

---

## Conclusiones

El proyecto demuestra cómo automatizar pruebas REST utilizando Karate y Maven de manera sencilla, ejecutándolas directamente desde IntelliJ con soporte integrado.

---

