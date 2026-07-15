# TopCap

[Read this README in English](README.md)

TopCap es una aplicacion nativa de e-commerce para Android desarrollada en Java con Firebase. El proyecto simula el flujo principal de compra de una tienda de gorras, incluyendo autenticacion, exploracion de productos, detalle de producto, manejo del carrito, validacion del checkout y confirmacion de compra.

Este repositorio esta pensado como proyecto de portafolio para mostrar fundamentos de Android, integracion con Firebase, navegacion entre multiples Activities y validaciones del lado del cliente dentro de una experiencia de compra movil completa.

## Descripcion General

Los usuarios pueden:

- Registrarse e iniciar sesion con Firebase Authentication
- Explorar productos cargados desde Firebase Realtime Database
- Abrir la pantalla de detalle de producto con carrusel de imagenes
- Agregar articulos a un carrito local
- Actualizar cantidades y revisar totales
- Completar un flujo de checkout con validaciones
- Finalizar una compra y limpiar el carrito

## Stack Tecnologico

- Java
- Android SDK
- AndroidX
- Material Components
- Firebase Authentication
- Firebase Realtime Database
- Firebase Storage
- Glide
- ViewPager2
- Dots Indicator

## Funcionalidades Principales

- Flujo Android de multiples pantallas usando Activities
- Autenticacion y registro respaldados por Firebase
- Carga del catalogo de productos en tiempo real
- Slider de imagenes en la pantalla de detalle
- Manejo del carrito en memoria con control de cantidades
- Validacion del formulario de checkout para envio y pago
- Layouts XML para modo portrait y landscape

## Estructura del Proyecto

```text
app/src/main/java/com/example/project
|- Main.java              # Pantalla de inicio
|- Login.java             # Flujo de registro e inicio de sesion
|- ProductGrid.java       # Pantalla de listado de productos
|- ProductDetails.java    # Pantalla de detalle de producto
|- Cart.java              # Resumen del carrito
|- Checkout.java          # Formulario de compra y pago
|- ThankYou.java          # Pantalla final de confirmacion
|- ProductAdapter.java    # Adapter de listado de productos
|- CartAdapter.java       # Adapter del carrito
|- ImagesPagerAdapter.java
|- CartManager.java       # Estado del carrito en memoria
|- Product.java
|- CartItem.java
|- User.java
`- utils/
   |- AuthNavigator.java
   `- InputValidator.java
```

## Datos de Firebase que Usa la App

La implementacion actual espera servicios y datos de Firebase similares a estos:

- Authentication
  - Registro e inicio de sesion con email y password
- Realtime Database
  - `users/`
  - `products/`

Cada producto debe incluir valores compatibles con el modelo `Product`:

- `id`
- `productName`
- `productPrice`
- `shortDescription`
- `longDescription`
- `images` como lista de URLs de imagen

## Requisitos

- Android Studio
- Android SDK para API 36
- Min SDK 33
- JDK 17 o superior
- Un proyecto de Firebase configurado para Android

## Configuracion

1. Abre la carpeta `Project` en Android Studio.
2. Asegurate de que Android Studio use su JDK integrado, u otra instalacion JDK 17+.
3. Crea tu propio proyecto de Firebase.
4. Activa Email/Password en Firebase Authentication.
5. Crea una Realtime Database y llena el nodo `products`.
6. Coloca tu propio archivo `google-services.json` dentro de `app/`.
7. Sincroniza Gradle y ejecuta la app.

## Verificaciones de Calidad

El proyecto fue verificado en este workspace con:

```powershell
.\gradlew.bat testDebugUnitTest --no-daemon
.\gradlew.bat lintDebug --no-daemon
```

## Notas Antes de Publicarlo

- No subas `app/google-services.json`
- No subas `local.properties`
- No subas artefactos generados dentro de `build/`
- Considera renombrar el package `com.example.project` por uno con dominio inverso real antes de una version final de produccion
- Agrega capturas de pantalla o un GIF corto para fortalecer el repositorio como pieza de portafolio

## Mejoras Futuras Sugeridas

- Persistir el carrito entre reinicios de la app
- Guardar ordenes completadas despues del checkout
- Agregar historial de pedidos
- Mejorar estados vacios y sin conexion
- Reemplazar nombres genericos por identificadores mas cercanos a produccion
- Ampliar la cobertura de pruebas unitarias para validaciones y flujo de carrito
