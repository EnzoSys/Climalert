# Climalert

---

## Contexto

Nos han encargado el diseño y desarrollo de Climalert, un Sistema de monitoreo climático y envío automático de alertas.
Climalert funcionará como un servicio autónomo, sin interfaz gráfica, cuya responsabilidad es conectarse periódicamente a un proveedor meteorológico externo, procesar los datos recibidos y notificar por correo electrónico a las entidades correspondientes cuando se detecten condiciones climáticas peligrosas o inusuales. Para esta primera iteración solamente consideraremos como “alerta” a una temperatura mayor a 35° y una humedad superior a 60%.

---

## Objetivos

El Sistema debe desarrollarse utilizando Spring Boot y deberán tenerse en cuenta los siguientes puntos:

### 1. Integración con proveedor externo de clima

- El sistema deberá integrarse vía REST con **[WeatherAPI](https://www.weatherapi.com/)**, mediante su endpoint `/current.json`.
- Ubicación consultada fija (por ejemplo: **CABA**).
- Cada **5 minutos**, el Sistema deberá obtener los datos climáticos actuales y almacenarlos localmente para registro histórico y análisis posterior.

### 2. Procesamiento de alertas meteorológicas

- Cada 1 minuto, el Sistema deberá analizar la última información disponible del clima.
- Si se detectan condiciones críticas deberá generarse una alerta (ver siguiente punto).

### 3. Notificación por correo electrónico

- Al generarse una alerta, el Sistema deberá enviar un correo a los siguientes destinatarios:

- `admin@clima.com`
- `emergencias@clima.com`
- `meteorologia@clima.com`

- El correo deberá incluir el detalle completo del clima.

---

# Resolucion

---

## Flujo del Sistema

**Recolección de datos (cada 5 minutos):**

ClimaScheduler → MonitoreoClimaticoService → WeatherApiClient (WeatherAPI)
→ RegistroClimatico.mapearDesde(clima) → RegistroClimaticoRepository.guardar()

**Evaluación de alertas (cada 1 minuto):**

ClimaScheduler → AlertaClimaticaService → RegistroClimaticoRepository.obtenerUltimo()
→ registro.esCondicionCritica() → NotificacionService.enviarAlerta()

---

## Cómo ejecutar

```bash
cd monitoreo-climatico
./mvnw spring-boot:run
```

(Con las variables de entorno ya configuradas, según se detalla arriba.)

---

## Tecnologías

- Java 21
- Spring Boot (Web, Mail, Scheduling)
- RestTemplate para integración con WeatherAPI
- JavaMailSender para envío de correos (probado con Mailtrap Sandbox)
- Lombok

---

## Configuración

El proyecto requiere las siguientes variables de entorno (no se versionan credenciales):

| Variable | Descripción |
|---|---|
| `WEATHER_API_KEY` | API Key de [WeatherAPI](https://www.weatherapi.com/) |
| `MAIL_USERNAME` | Usuario SMTP (Mailtrap) |
| `MAIL_PASSWORD` | Contraseña SMTP (Mailtrap) |

Estas variables se referencian en `application.yaml` mediante `${VARIABLE}` y deben configurarse en el entorno de ejecución (por ejemplo, en las "Environment variables" de la configuración de ejecución de IntelliJ).

```yaml
rest-clima:
  base-url: https://api.weatherapi.com/v1
  api-key: ${WEATHER_API_KEY}
  ubicacion: "-34.6037,-58.3816"  # CABA

spring:
  mail:
    host: sandbox.smtp.mailtrap.io
    port: 2525
    username: ${MAIL_USERNAME}
    password: ${MAIL_PASSWORD}
```
