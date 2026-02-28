# Prueba TV Azteca Android

## Descripción

Aplicación Android de catálogo de películas de **Studio Ghibli**. Muestra un listado por secciones (Destacados, Nuevos, Populares, Todos), pantalla de detalle por película con reproductor de video/trailer, y manejo de estados (carga, éxito, error) con soporte offline y reintento cuando no hay internet.

**Tecnologías:** Kotlin, Jetpack Compose, Material 3, Hilt, Retrofit, Coil, Media3 (ExoPlayer), Navigation Compose.

**API:** [Studio Ghibli API](https://ghibliapi.vercel.app/) (sin autenticación).

---

## Autor

*Luis Mario Vanegas Cruz*

---

## Requisitos

- **Android Studio** (recomendado Ladybug o superior) o línea de comandos con SDK Android
- **JDK 11** o superior
- **Android SDK** con:
  - `compileSdk` 36
  - `minSdk` 26
  - `targetSdk` 36

---

## Compilación

### Desde Android Studio

1. Abre el proyecto: **File → Open** y selecciona la carpeta del proyecto.
2. Espera a que Gradle sincronice (Sync Project with Gradle Files).
3. Para compilar sin ejecutar:
   - **Build → Make Project** (Ctrl+F9 / Cmd+F9)
   - o solo compilar Kotlin: **Build → Compile 'app'**.

### Desde terminal (Gradle)

En la raíz del proyecto (`pruebatvaztecaandroid`):

```bash
# Compilar debug (APK de prueba)
./gradlew assembleDebug

# Solo compilar código Kotlin (más rápido para verificar cambios)
./gradlew compileDebugKotlin
```

El APK generado estará en:

`app/build/outputs/apk/debug/app-debug.apk`

---

## Ejecución

### En un dispositivo o emulador

1. Conecta un dispositivo con **depuración USB** activada o inicia un **emulador** (API 26 o superior).
2. Desde Android Studio: pulsa **Run** (▶) o **Shift+F10**.
3. Desde terminal:

```bash
# Instalar y lanzar la app en el dispositivo/emulador por defecto
./gradlew installDebug
adb shell am start -n com.tvazteca.prueba_tv_azteca_android/.MainActivity
```

### Ejecutar tests unitarios

```bash
./gradlew testDebugUnitTest
```

Los reportes se generan en `app/build/reports/tests/testDebugUnitTest/`.

---

## Instrucciones de uso (dentro de la app)

1. **Pantalla principal (Catálogo)**  
   - Al abrir la app se cargan las películas desde la API.  
   - Secciones: **Destacados** (carrusel), **Nuevos**, **Populares**, **Todos**.  
   - Toca una película para ir al detalle.

2. **Pull to refresh**  
   - En el catálogo o en la pantalla de error, arrastra hacia abajo para volver a cargar los datos.

3. **Sin conexión**  
   - Si no hay internet, se muestra un diálogo **"Sin conexión"** con botón **"Reintentar"**.  
   - Funciona igual en catálogo y en detalle.

4. **Pantalla de detalle**  
   - Banner, **trailer/video** (reproductor), título, año, duración, puntuación, director, productor y descripción.  
   - El video usa una URL por defecto (la API no incluye trailers).

5. **Caché**  
   - Los datos se guardan en memoria; si la red falla, se muestran los últimos datos cargados.  
   - Las imágenes se cachean en memoria y disco (Coil).

6. **Estado vacío**  
   - Si el catálogo no tiene películas, se muestra un mensaje y se puede usar pull to refresh.

7. **Reintentar en error**  
   - En cualquier pantalla de error (no solo sin internet) hay botón **"Reintentar"** para volver a cargar.

8. **Extra/Compartir**  
   - En el detalle de una película, el botón **"Compartir"** abre el selector del sistema para enviar título, año y descripción por apps (WhatsApp, correo, etc.).

---

## Propuestas de mejora a futuro

### 1. Login y registro con Firebase Authentication
Integrar **Firebase Authentication** para permitir que los usuarios creen una cuenta y accedan con correo y contraseña, o mediante proveedores sociales como Google y Facebook. Esto habilitaría funcionalidades personalizadas por usuario, como sincronizar favoritos en la nube, historial de reproducción y preferencias, todo respaldado por **Firestore** o **Realtime Database**.

### 2. Monitoreo de errores con Firebase Crashlytics
Integrar **Firebase Crashlytics** para detectar, registrar y analizar fallos en tiempo real. Permite recibir reportes detallados de crashes con el stack trace completo, versión de la app y dispositivo afectado, facilitando la identificación y corrección de errores en producción de forma rápida y prioritaria.

### 3. Persistencia local con Room
Actualmente el caché es en memoria y se pierde al cerrar la app. Integrar **Room** permitiría conservar los datos entre sesiones y ofrecer una experiencia offline completa sin necesidad de conexión previa.

### 4. Paginación con Paging 3
El listado "Todos" carga todas las películas de una sola vez. Adoptar **Paging 3** mejoraría el rendimiento y la memoria, especialmente si el catálogo crece o se conecta a una API con más contenido.

### 5. Búsqueda y filtros
Añadir una barra de búsqueda por título y filtros por director, año o puntuación para que el usuario encuentre películas más rápidamente dentro del catálogo.

### 6. Trailers reales mediante YouTube o servidor propio
La API de Ghibli no provee URLs de trailers. Se podría integrar la **YouTube Data API** o mantener un backend propio que asocie cada película con su trailer oficial en YouTube o en un CDN.

### 7. Favoritos
Permitir al usuario marcar películas como favoritas y acceder a ellas en una sección dedicada, con persistencia en Room o DataStore.

### 8. Notificaciones push
Integrar **Firebase Cloud Messaging (FCM)** para enviar notificaciones cuando se agreguen nuevas películas o contenido destacado.

### 9. Tests de integración y UI con Espresso / Compose Testing
Ampliar la cobertura de pruebas añadiendo tests de integración para los repositorios y tests de UI con **Compose Testing** o **Espresso** para las pantallas principales.

### 10. Accesibilidad (a11y)
Revisar y mejorar el soporte de **TalkBack**, añadir `contentDescription` en todos los elementos interactivos e imágenes, y garantizar contraste de colores adecuado conforme a WCAG 2.1.

### 11. Internacionalización (i18n)
Extraer todos los textos a archivos de recursos `strings.xml` y añadir traducciones al inglés (y otros idiomas) para facilitar la distribución de la app a nivel internacional.

---

## Estructura del proyecto (resumen)

```
app/src/main/java/com/tvazteca/prueba_tv_azteca_android/
├── common/constants/     # Constantes (rutas API, navegación, etc.)
├── di/                   # Módulos Hilt (red, catálogo)
├── features/main/
│   ├── data/             # API, DTOs, repositorio, caché en memoria
│   ├── domain/           # Modelos, repository interface, use cases
│   └── presentation/     # ViewModels, UI (CatalogScreen, DetailScreen), UiState
├── navigation/           # Rutas y NavHost
└── ui/
    ├── components/       # CarouselCard, FilmCard, TrailerPlayer, etc.
    └── theme/             # Colores, tipografía, Dimens
```

---

## Licencia

Uso según políticas del proyecto / TV Azteca.
