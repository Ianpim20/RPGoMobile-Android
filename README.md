# RP Go Mobile

Aplicación móvil Android desarrollada para gestionar los procesos principales de RP Training, incluyendo clientes, rutinas, ejercicios, pagos y control de acceso.

## Descripción

RP Go Mobile permite centralizar la información utilizada por un entrenador personal para administrar sus clientes, asignar rutinas de entrenamiento, registrar ejercicios y controlar los pagos realizados.

La aplicación fue desarrollada como parte de una evidencia del programa de formación Análisis y Desarrollo de Software del SENA.

## Objetivo general

Desarrollar una aplicación móvil para dispositivos Android que permita gestionar de manera organizada la información relacionada con clientes, rutinas, ejercicios y pagos de un servicio de entrenamiento personalizado.

## Módulos implementados

### Inicio de sesión

- Validación de credenciales.
- Protección del acceso a los módulos internos.
- Persistencia de sesión mediante SharedPreferences.
- Cierre de sesión desde la pantalla principal.

### Clientes

- Registro de clientes.
- Consulta de clientes almacenados.
- Actualización de información.
- Eliminación de registros.
- Validación de los campos del formulario.

### Rutinas

- Registro de rutinas.
- Asociación de cada rutina con un cliente.
- Edición y eliminación de rutinas.
- Definición de descripción y días de entrenamiento por semana.

### Ejercicios

- Asociación de ejercicios con una rutina.
- Registro de grupo muscular.
- Control de series y repeticiones.
- Configuración del tiempo de descanso.
- Registro de observaciones.
- Edición y eliminación de ejercicios.

### Pagos

- Registro de pagos por cliente.
- Control de concepto, fecha y estado.
- Edición y eliminación de pagos.
- Cálculo automático del total recibido.
- Formato de moneda colombiana.

## Tecnologías utilizadas

- Kotlin.
- Android Studio.
- Jetpack Compose.
- Material Design 3.
- Room Database.
- SQLite.
- ViewModel.
- StateFlow.
- Coroutines.
- Gradle con Kotlin DSL.
- KSP.
- JUnit.
- Git y GitHub.

## Arquitectura

El proyecto utiliza una arquitectura basada en MVVM y separación por capas.

```mermaid
flowchart TD
    UI[Interfaz Jetpack Compose]
    VM[ViewModel]
    REPO[Repository]
    DAO[DAO]
    DB[Room Database]
    SQLITE[(SQLite)]

    UI --> VM
    VM --> REPO
    REPO --> DAO
    DAO --> DB
    DB --> SQLITE
```

### Flujo de información

1. La interfaz recibe las acciones del usuario.
2. El ViewModel procesa el estado y las reglas de negocio.
3. El Repository comunica el ViewModel con la capa de datos.
4. Los DAO ejecutan las consultas sobre Room.
5. Room almacena la información en SQLite.
6. StateFlow actualiza automáticamente la interfaz.

## Relaciones principales

```mermaid
erDiagram
    CLIENTE ||--o{ RUTINA : tiene
    CLIENTE ||--o{ PAGO : realiza
    RUTINA ||--o{ EJERCICIO : contiene

    CLIENTE {
        int id
        string nombre
        int edad
        double peso
        double altura
        string objetivo
        string genero
        boolean activo
    }

    RUTINA {
        int id
        int clienteId
        string nombre
        string descripcion
        int diasPorSemana
        boolean activa
    }

    EJERCICIO {
        int id
        int rutinaId
        string nombre
        string grupoMuscular
        int series
        int repeticiones
        int descansoSegundos
        string observaciones
    }

    PAGO {
        int id
        int clienteId
        double valor
        string fecha
        string concepto
        string estado
    }
```

## Organización de paquetes

```text
com.rptraining.rpgomobile
├── data
│   ├── local
│   │   ├── dao
│   │   ├── RpGoDatabase
│   │   └── SessionManager
│   └── repository
├── di
├── model
├── navigation
├── ui
│   ├── clientes
│   ├── components
│   ├── ejercicios
│   ├── home
│   ├── login
│   ├── pagos
│   ├── rutinas
│   └── theme
├── utils
├── viewmodel
├── MainActivity
└── RpGoApplication
```

## Credenciales académicas de prueba

```text
Correo: entrenador@rpgo.com
Contraseña: RpGo2026
```

Estas credenciales se utilizan exclusivamente para demostrar el funcionamiento académico del control de acceso.

En un entorno de producción, la autenticación debería implementarse mediante un servidor seguro, contraseñas cifradas y comunicación HTTPS.

## Pruebas unitarias

El proyecto incluye pruebas locales desarrolladas con JUnit para verificar:

- Datos válidos e inválidos de clientes.
- Cantidad de días permitida para rutinas.
- Series y repeticiones de ejercicios.
- Valores válidos e inválidos de pagos.
- Credenciales correctas e incorrectas.

Resultado obtenido:

```text
10 pruebas ejecutadas
10 pruebas aprobadas
0 pruebas fallidas
```

## Requisitos de ejecución

- Android Studio.
- Java 11 o superior.
- Android SDK.
- Dispositivo o emulador con Android 7.0 o superior.
- Nivel mínimo de API: 24.

## Ejecución desde Android Studio

1. Clonar o descargar el repositorio.
2. Abrir la carpeta del proyecto en Android Studio.
3. Esperar la sincronización de Gradle.
4. Seleccionar un emulador o dispositivo Android.
5. Ejecutar la configuración `app`.

## Instalación mediante APK

La evidencia incluye un archivo APK de depuración generado mediante Android Studio y probado satisfactoriamente en un dispositivo virtual.

El APK permite comprobar:

- Inicio y cierre de sesión.
- Persistencia de datos.
- Gestión de clientes.
- Gestión de rutinas.
- Gestión de ejercicios.
- Gestión de pagos.
- Navegación entre módulos.

## Control de versiones

El proyecto utiliza Git para el control de versiones y GitHub como repositorio remoto.

Repositorio:

```text
https://github.com/Ianpim20/RPGoMobile-Android
```

## Autor

**Iván David Pimienta Buelvas**

Programa de formación:

**Análisis y Desarrollo de Software**

Proyecto formativo:

**RP Training — RP Go Mobile**
