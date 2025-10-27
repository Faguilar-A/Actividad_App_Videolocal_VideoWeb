
# 🎵 Aplicación Multimedia para Android

##  📱 Descripción

Una aplicación Android  que integra tres tipos de contenido multimedia:
- Reproducción de videos locales (MP4)
- Visualización de videos de YouTube embebidos
- Reproducción de sonidos (MP3) mediante botones


## Informacion Tecnica

- Versión de Android: Android pixel 7 (API 31) ![GPLv3 License](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)

- Versión de AGP: 8.1.3![GPLv3 License](https://img.shields.io/badge/AGP-8.1.3-success?style=for-the-badge)

- Lenguaje de programación: Java ![GPLv3 License](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
## 🚀 Características

**🎬 Video Local**
- Reproducción de videos MP4 almacenados localmente

- Controles de reproducción integrados (play, pause, seek)

- Interfaz de usuario intuitiva para control de video

**🌐 Video Online**
- Integración con YouTube mediante WebView

- Soporte para JavaScript y contenido web embebido

- Navegación dentro de la aplicación

**🔊 Sonido MP3**
- Reproducción de efectos de sonido locales

- Activación mediante botones interactivos

- Gestión de recursos de audio nativos

##  🎯 Funcionalidades Principales

**1.Reproducción de Video Local**

- Carga videos desde la carpeta `res/raw/`

- Controles de reproducción nativos

- Reproducción automática al iniciar

**2.Visualización de YouTube**

- Carga videos mediante ID de YouTube

- Interfaz web optimizada

- Navegación segura dentro de la app

**3.Reproducción de Sonido**

- Efectos de sonido en formato MP3

- Activación por eventos de botón

- Gestión eficiente de recursos de audio
## Screenshots

![App Screenshot](https://via.placeholder.com/468x300?text=App+Screenshot+Here)
![App Screenshot](https://via.placeholder.com/468x300?text=App+Screenshot+Here)
![App Screenshot](https://via.placeholder.com/468x300?text=App+Screenshot+Here)
![App Screenshot](https://via.placeholder.com/468x300?text=App+Screenshot+Here)


## 🚀 Instalación y Uso

**⏬Descargar la APK**


**1.** Descarga `app-debug.apk`

**2.** Instala en tu dispositivo Android


**🤳Como Usar**

**1.Video Local:** Se reproduce automáticamente al iniciar la app

**2.YouTube:** Carga automáticamente el video configurado

**3.Sonido:** Presiona el botón "Reproducir Sonido" para escuchar el audio

## 🔧Personalización

**🆕Agregar Nuevos Videos**

**1.** Coloca el archivo MP4 en `res/raw/`

**2.** Actualiza la referencia en `MainActivity.java`:
```
String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.nuevo_video;
```
**▶️Cambiar Videos de Youtube**

Modifica el ID del video en el código:
```
String videoUrl = "https://www.youtube.com/embed/ID_DEL_VIDEO";
```
**🎵Agregar Nuevos Sonidos**

**1.** Añade el archivo MP3 a `res/raw/`

**2.** Actualiza la referencia en el MediaPlayer
## 👨‍💻Authors
 **Francisco Aguilar**
- [@Faguilar](https://github.com/Faguilar-A)



# ⭐ ¡No olvides darle una estrella al proyecto si te fue útil!                   ¡Disfruta usando MineApp! 🎉
