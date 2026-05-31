# JC Navigation App
<img width="1254" height="1254" alt="navigation" src="https://github.com/user-attachments/assets/908db03e-6ae7-4a74-a95f-b413080f4cdc" />

Proyecto Android educativo desarrollado con Kotlin y Jetpack Compose para practicar distintos patrones de navegacion en una aplicacion moderna.

La app muestra ejemplos simples de navegacion usando componentes de Material 3 y Navigation Compose. El objetivo principal es servir como base de estudio para entender como se estructura una app Compose, como se conectan pantallas reutilizables y como se alternan diferentes experiencias de navegacion desde un mismo punto de entrada.

## Que muestra la app

- Una navegacion inferior con `NavigationBar`.
- Un menu lateral con `ModalNavigationDrawer`.
- Un modal inferior con `ModalBottomSheet`.
- Pantallas de ejemplo para inicio, perfil y exploracion.
- Una pantalla de login/registro usada como contenido visual dentro del bottom sheet.

Por defecto, el proyecto queda iniciando en `BottomSheetView()`.

## Arquitectura del proyecto

El proyecto esta organizado por responsabilidad:

```text
app/src/main/java/com/example/jcnavigationapp/
├── MainActivity.kt
├── components/
├── navigation/
│   ├── Destination.kt
│   ├── bottom_nav/
│   ├── bottom_sheets/
│   └── drawer/
├── navigationbar/
├── screens/
└── ui/theme/
```

### `MainActivity.kt`

Es el punto de entrada de la aplicacion. Dentro de `setContent`, se aplica el tema `JCNavigationAppTheme` y se elige que demo de navegacion se quiere ejecutar.

Actualmente esta configurado asi:

```kotlin
JCNavigationAppTheme {
    //NavigationBarView()
    //DrawerView()
    BottomSheetView()
}
```

Para probar las distintas navegaciones, hay que comentar y descomentar manualmente las pantallas:

```kotlin
JCNavigationAppTheme {
    NavigationBarView()
    //DrawerView()
    //BottomSheetView()
}
```

```kotlin
JCNavigationAppTheme {
    //NavigationBarView()
    DrawerView()
    //BottomSheetView()
}
```

```kotlin
JCNavigationAppTheme {
    //NavigationBarView()
    //DrawerView()
    BottomSheetView()
}
```

Dejar solo una vista activa a la vez evita superponer estructuras de navegacion distintas.

### `navigation/Destination.kt`

Define las rutas disponibles de la app mediante un `enum class`. Cada destino contiene:

- `route`: identificador interno usado por Navigation Compose.
- `label`: texto visible en elementos de navegacion.
- `icon`: icono asociado al destino.
- `contentDescription`: descripcion para accesibilidad.

Los destinos actuales son:

- `HOME`
- `ACCOUNT`
- `EXPLORE`

### `navigation/bottom_nav/Navigation.kt`

Contiene `AppNavHost`, el `NavHost` compartido por la navegacion inferior y el drawer. Este componente decide que pantalla renderizar segun la ruta activa:

- `HomeView`
- `AccountView`
- `ExploreView`

### `navigationbar/NavigationBarScreen.kt`

Implementa `NavigationBarView`, una navegacion inferior con `NavigationBar`, `NavigationBarItem` y un `NavController`.

Sirve para probar navegacion por tabs inferiores entre las pantallas principales.

### `navigation/drawer/DrawerScreen.kt`

Implementa `DrawerView`, una navegacion lateral con `ModalNavigationDrawer`, `ModalDrawerSheet` y `NavigationDrawerItem`.

El drawer reutiliza `AppNavHost`, por lo que comparte las mismas rutas y pantallas que la navegacion inferior.

### `navigation/bottom_sheets/BottomSheetScreen.kt`

Implementa `BottomSheetView`, la pantalla activa por defecto.

Muestra un `Scaffold` con una barra superior y un boton central. Al presionar el boton se abre un `ModalBottomSheet` que incrusta `LoginView`.

Importante: el login que se muestra dentro de este bottom sheet es solo UI. No tiene funcionalidad real de autenticacion, no hace login, no registra usuarios y no se conecta a ningun servicio externo.

### `screens/`

Contiene las pantallas visuales usadas por las distintas navegaciones:

- `HomeScreen.kt`
- `AccountScreen.kt`
- `ExploreScreen.kt`
- `LoginScreen.kt`
- `CursosANTScreen.kt`

Estas pantallas estan pensadas como ejemplos de interfaz para practicar navegacion y composables.

### `components/`

Contiene composables reutilizables para imagenes y campos personalizados.

### `ui/theme/`

Define la configuracion visual general de Compose:

- colores
- tipografias
- tema principal `JCNavigationAppTheme`

## Tecnologias usadas

- Kotlin
- Android Gradle Plugin
- Jetpack Compose
- Material 3
- Navigation Compose
- Coil

## Como ejecutar

1. Abrir el proyecto en Android Studio.
2. Sincronizar Gradle.
3. Elegir un emulador o dispositivo fisico.
4. Ejecutar la app.

Para cambiar la demo visible, editar `MainActivity.kt` y dejar activa solo una de estas opciones:

- `NavigationBarView()`
- `DrawerView()`
- `BottomSheetView()`

## Objetivo educativo

Este proyecto fue creado para aprender y comparar formas comunes de navegacion en Jetpack Compose. No esta pensado como una app productiva ni como una base comercial, sino como material de practica para entender la organizacion, composicion y reutilizacion de pantallas en Android.

## Licencia

Este proyecto se distribuye bajo una licencia de uso educativo y no comercial. Ver el archivo [LICENSE](LICENSE) para mas detalles.
