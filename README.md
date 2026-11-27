# 🦊 ITQ QuickFox Draw - Aplicación de Dibujo y Lienzo para Android

**QuickFox Draw** es una aplicación moderna, ligera y completa para dibujar en Android, desarrollada en Java y XML bajo las pautas de diseño de Material Design 3. Este proyecto sirve como una referencia práctica y educativa para estudiantes que están aprendiendo desarrollo de aplicaciones Android.

---

## 📖 Descripción

QuickFox Draw proporciona una superficie intuitiva para dibujo a mano alzada donde los usuarios pueden realizar trazos, dibujar, borrar, personalizar tamaños de pincel y colores, importar fotografías de fondo para realizar anotaciones, y guardar/compartir sus creaciones directamente en la galería del dispositivo.

La aplicación sigue las mejores prácticas del diseño moderno de interfaz en Android, incluyendo el manejo de márgenes para pantallas borde a borde (edge-to-edge), soporte multilenguaje localizado (español e inglés) y gestión de almacenamiento compatible con Scoped Storage de Android.

---

## ✨ Características y Funcionalidades

1. **🎨 Superficie de Dibujo a Mano Alzada**:
   - Renderizado suave de trazos vectoriales.
   - Pila de historial **Deshacer y Rehacer** (Undo & Redo) para revertir o restaurar los trazos del pincel.

2. **🖌️ Controles de Color y Pincel**:
   - **Diálogo de Selector de Color Personalizado**: Selecciona cualquier color RGB mediante una rueda de color interactiva y un selector cuadrado.
   - **Muestrario de Colores Rápido**: Acceso de un solo toque a colores comunes (Negro, Rojo, Azul, Verde, Amarillo, Naranja, Morado).
   - **Modo Borrador**: Herramienta de borrador dedicada que cambia el color del pincel para que coincida con el fondo del lienzo.
   - **Grosor de Pincel Ajustable**: `RangeSlider` dinámico con un indicador de tamaño en tiempo real en píxeles (ej. `Tamaño: 10 px`).

3. **🖼️ Opciones de Lienzo y Fondo**:
   - Cambia entre los modos de **Lienzo Blanco** y **Lienzo Oscuro**.
   - **Importar Fotografía de Fondo**: Selecciona una imagen de la galería de fotos para realizar bocetos o anotaciones sobre ella.

4. **💾 Exportación y Compartición**:
   - **Exportación a la Galería**: Guarda el trabajo artístico directamente en `Pictures/DrawingApp` utilizando las APIs modernas de Scoped Storage de `MediaStore` (compatible con Android 10+ / API 29-34+).
   - **Compartir al Instante**: Comparte los dibujos generados en formato PNG directamente hacia otras aplicaciones mediante `Intent.ACTION_SEND`.

5. **🛡️ Seguridad y Usabilidad**:
   - **Protección para Limpiar el Lienzo**: Diálogo de confirmación (`AlertDialog`) antes de borrar el lienzo de dibujo.
   - **Manejo de Insets en la Barra de Estado**: Utiliza `ViewCompat.setOnApplyWindowInsetsListener` para garantizar que los controles nunca queden cubiertos por muescas (notches) o barras del sistema.

---

## 📦 Librerías y Dependencias

| Librería | Módulo / Dependencia | Propósito |
| :--- | :--- | :--- |
| **DrawingCanvas** | `com.github.Miihir79:DrawingCanvas:1.1.2` | Vista de superficie de dibujo principal y gestión de la traza para deshacer/rehacer. |
| **ColorPicker** | `com.github.Dhaval2404:ColorPicker:2.3` | Diálogo selector de color Material para la selección de colores RGB personalizados. |
| **Material Components** | `com.google.android.material:material:1.14.0` | AppBars, Material Toolbars, RangeSliders y Diálogos. |
| **AndroidX Core & Activity**| `androidx.activity:activity-ktx:1.13.0` | Contratos de Activity Result para la selección de fotos y APIs modernas de ciclo de vida. |

---

## 🛠️ Estructura del Proyecto y Archivos Clave

```
ITQQuickFoxDraw/
├── app/
│   ├── src/main/
│   │   ├── java/com/itq/quickfoxdraw/
│   │   │   └── MainActivity.java           # Activity principal con la lógica y escuchadores de eventos
│   │   └── res/
│   │       ├── layout/
│   │       │   └── activity_main.xml       # Diseño de la interfaz con MaterialToolbar y el Lienzo de Dibujo
│   │       ├── menu/
│   │       │   └── main_menu.xml           # Menú de la barra superior (Importar foto, Modos de lienzo)
│   │       ├── drawable/
│   │       │   ├── bg_circle_button.xml    # Forma de botón circular con efecto ripple
│   │       │   ├── bg_color_swatch.xml     # Fondo ovalado para muestras de color rápido
│   │       │   └── eraser_icon.xml         # Ícono vectorial del borrador
│   │       ├── values/
│   │       │   ├── colors.xml              # Paleta de colores de la marca ITQ
│   │       │   ├── strings.xml             # Recursos de cadenas de texto por defecto
│   │       │   └── themes.xml              # Tema de la aplicación Material 3
│   │       └── values-es/
│   │           └── strings.xml             # Cadenas de texto localizadas en español
├── build.gradle.kts                        # Configuración de compilación raíz
├── settings.gradle.kts                     # Gestión de repositorios y plugins (JitPack habilitado)
└── README.md                               # Documentación del proyecto
```

---

## 💻 Cómo Compilar y Ejecutar

### Requisitos Previos
- **Android Studio** (se recomienda Ladybug / 2024.2 o superior).
- **JDK 11** o superior.
- **Android SDK** API 34+ instalado.
- Dispositivo físico o Emulador ejecutando Android 7.0 (API 24) o superior.

### Pasos para Compilar
1. **Clonar o Abrir el Proyecto**:
   Abre Android Studio y selecciona `Open` -> navega hasta la carpeta `ITQQuickFoxDraw`.

2. **Sincronización de Gradle**:
   Permite que Android Studio sincronice las dependencias de Gradle (asegúrate de tener conexión a Internet para que JitPack pueda resolver `DrawingCanvas` y `ColorPicker`).

3. **Compilar el APK**:
   - En Android Studio: Haz clic en `Build` > `Make Project` (o presiona `Ctrl + F9` / `Cmd + F9`).
   - Desde la Línea de Comandos:
     ```bash
     ./gradlew assembleDebug
     ```
     *(En Windows: `gradlew.bat assembleDebug`)*

4. **Ejecutar la Aplicación**:
   Selecciona tu dispositivo conectado o emulador y presiona **Run** (`Shift + F10`).

---

## 🎓 Conceptos Clave Demostrados (Valor Educativo)

Para los estudiantes que estén analizando este código fuente, presten especial atención a:

1. **Scoped Storage (`MediaStore`)**:
   - Revisa `saveBitmapToStorage()` en `MainActivity.java`. Utiliza `ContentValues` y `getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)` en lugar de la escritura directa de archivos (obsoleta), garantizando el cumplimiento de las políticas de almacenamiento a partir de Android 10.

2. **API Moderna de Activity Result**:
   - Examina `pickImageLauncher` en `MainActivity.java`. Utiliza `registerForActivityResult(new ActivityResultContracts.GetContent(), ...)` lo cual reemplaza los métodos obsoletos `startActivityForResult()` y `onActivityResult()`.

3. **Manejo de Insets de Ventana (Window Insets)**:
   - Revisa `ViewCompat.setOnApplyWindowInsetsListener()` dentro de `onCreate()`. Ajusta dinámicamente el relleno (padding) para recortes de pantalla, muescas de cámara y barras de navegación.

4. **Localización de Recursos**:
   - Observa cómo los textos de la interfaz están separados en `res/values/strings.xml` y `res/values-es/strings.xml`, lo que permite el cambio automático de idioma según la configuración del dispositivo.
