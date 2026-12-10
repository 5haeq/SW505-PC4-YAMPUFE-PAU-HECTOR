# SW505-PC4-YAMPUFE-PAU-HECTOR

**Curso:** SW505 — Construcción de Software  
**Autor:** YAMPUFE PAU HECTOR

## Sistema simple de matricula

Ejemplo universitario en Java que aplica tres patrones de diseno.

## Patrones utilizados

### Builder

`Estudiante` y `SolicitudMatricula` tienen varios datos opcionales o de configuracion. Sus clases `Builder` permiten construir objetos paso a paso y validar los datos al llamar a `build()`.

### Strategy

`EstrategiaDescuento` define el contrato para calcular descuentos. `DescuentoRegular`, `DescuentoBecado` y `DescuentoConvenio` contienen reglas distintas que pueden intercambiarse sin modificar `ServicioMatricula`.

### Factory Method

`Notificador` declara `crearNotificacion()`. `NotificadorEmail` y `NotificadorSms` deciden que producto crear, mientras el servicio solo utiliza la operacion `notificar()`.

## Ejecutar

En VS Code, abre **Terminal > Run Task** y selecciona **Java: Ejecutar sistema de matricula**.

Desde la terminal:

```text
javac -d out src/matricula/*.java
java -cp out matricula.Main
```
