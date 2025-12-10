📱 Pastelería Mil Sabores – Aplicación Móvil + Microservicios

Proyecto académico desarrollado en Android con arquitectura MVVM, conectado a tres microservicios independientes en Spring Boot, integrando API externa, base de datos MySQL, pruebas unitarias y funcionalidades nativas del dispositivo.

📌 Descripción del Proyecto

Pastelería Mil Sabores es una aplicación móvil que permite a los usuarios:

Registrarse e iniciar sesión

Ver un catálogo de productos

Agregar productos al carrito

Generar pedidos

Visualizar su historial

Ver frases desde una API externa

Utilizar la cámara del dispositivo

Recibir datos de microservicios reales conectados a base de datos

El proyecto incluye 3 microservicios: Users, Catalog y Orders, cada uno con su propia lógica, endpoints y persistencia.

🏛️ Arquitectura del Proyecto
🔹 Frontend (Android — MVVM)

View (UI): Jetpack Compose

ViewModel: Manejo de estado y lógica

Repository: Conexión a microservicios

Retrofit: Comunicación por HTTP

Corutinas: Llamadas asíncronas sin bloquear la UI

🔹 Backend (Microservicios Spring Boot)

Users-service: Registro e inicio de sesión

Catalog-service: Gestión de productos

Orders-service: Creación y consulta de pedidos

MySQL: Persistencia de datos

Spring Web + JPA: Lógica REST y acceso a BD

🧩 Características Principales
✔ Autenticación de usuarios

Login y registro conectados al microservicio Users.

✔ Catálogo de productos

Cargado dinámicamente desde Catalog-service.

✔ Carrito de compras

Manejo local del estado con ViewModel.

✔ Creación de pedidos

Envía pedidos reales al microservicio Orders y los guarda en MySQL.

✔ Historial de pedidos

Consulta remota del historial del usuario.

✔ API externa

Frases motivacionales desde ZenQuotes.

✔ Funcionalidad nativa

Acceso a la cámara del dispositivo Android.

✔ Pruebas unitarias

Tests para validar lógica del carrito (CartViewModelTest).

✔ APK firmado

Aplicación lista para distribución.

🛠️ Tecnologías Usadas
Frontend

Kotlin

Android Studio

Jetpack Compose

Navigation

ViewModel + StateFlow

Retrofit

Coroutines

Backend

Spring Boot

Spring Web

Spring Data JPA

Maven

MySQL

🔌 Microservicios
Users Service

POST /api/usuarios/login

POST /api/usuarios/register

Catalog Service

GET /api/productos

Orders Service

POST /api/pedidos

GET /api/pedidos/usuario/{id}

🌐 API Externa

ZenQuotes API
Usada para mostrar frases motivacionales en la pantalla principal.

🧪 Pruebas Unitarias

El proyecto incluye pruebas unitarias para validar la lógica interna del carrito:

Agregar productos

Actualizar cantidades

Recalcular totales

Vaciar carrito

Todo verificado mediante la clase CartViewModelTest con resultados exitosos.

📷 Funcionalidad Nativa: Cámara

La aplicación integra el uso de la cámara del dispositivo, cumpliendo con el requisito de acceso a recursos nativos.

📦 Compilación y APK

Para generar el APK firmado:

Build → Generate Signed Bundle / APK

Crear/usar keystore

Modo Release

Exportar app-release.apk

El proyecto incluye el archivo firmado.

📂 Estructura del Proyecto (Android)
app/
 └── java/
       └── com.example.pasteleriamilsabores/
              ├── ui/
              │    ├── screens/
              │    └── viewmodel/
              ├── data/
              │    ├── model/
              │    └── remote/
              └── MainActivity.kt

🤝 Participación Técnica

El desarrollo incluye evidencia en:

GitHub (commits, control de versiones)

Trello (planificación y seguimiento de tareas)

👨‍💻 Autor

Abraham Lopez - Gabriel Ferrufino
DSY1105 – Diseño de Aplicaciones Móviles

📄 Licencia

Uso académico y educativo.
