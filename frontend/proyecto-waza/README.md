# 🌄 Identidades – Sitio Web Oficial  
Proyecto final desarrollado en **Vite** + **React.js**, diseñado para incripciones, visualización de noticias, galeria,reserva de entradas, y contar la historia del Ballet Folklórico "Identidades".

---

## 📌 Características principales

### 🎨 Diseño fiel al original
- Header con navegación y logotipo.
- Video inicial de bienvenida.
- Sección de frase con efecto de aparición suave.
- Carruseles horizontales automáticos (derecha → izquierda / izquierda → derecha).
- Banderas animadas con transición fluida y video circular.
- Sección de elencos con efectos hover y colores temáticos.
- Presentación más reciente con contador.
- Sección de noticias.
- Galería animada en loop infinito.
- Sección de contacto con iconos interactivos.
- Seccion de noticias
- Seccion de presentaciones, para la compra de asientos en presentaciones futuras
- Seccion de inscripciones, donde se puede rellenar un formulario para inscribirse
- Seccion de galeria, donde se cuenta con una gran cantidad de fotos a lo largo de nuestras presentaciones
- Seccion "Sobre Identidades" donde se cuenta la historia, se muestra a los profesores y un poco del recorrido del ballet

---

## 📁 Estructura de carpetas

```md
public/
    store/
        Imagenes/
            banderas/
            banners/
            carrusel horizontal/
            carrusel vertical/
            ciudades/
            Elencos/
            inscripcionesmenu/
            noticias/
            profes/
            viajes/
            posters/
            logoIdentidades.png
        videos/
            videosbaile/
            tradiciones.mp4/

        noticias.json/
        presentaciones.json/

src/
    assets/
    components/
        cabecera.css/
        cabecera.jsx/
        EventCard.jsx/
        EventList.css/
        EventList.jsx/
        GaleriaP.css/
        GaleriaP.jsx/
        home.css/
        home.jsx/
        Inscripciones.css/
        InscripcionesP.jsx/
        piePagina.css/
        piePagina.jsx/
        Presentaciones.css/
        Presentaciones.jsx/
        ScrollStack.css/
        ScrollStack.jsx/
        SobreIdentidades.css/
        SobreIdentidades.jsx/
        TicketSelecto.jsx/
    routers/
    styles/
    supbase/
    utils/
    views/
        App.css/
        App.jsx/
        index.css/
        main.jsx/
    

---


## 🚀 Instalación y ejecución


## 🚀 Instalación y ejecución

### 📌 Requisitos

- Node.js 16 o superior
- Tener un editor de código (recomendado VS Code)

## 💡 Creación del proyecto

    El proyecto fue inicializado usando Vite con la plantilla de React:
    -npm create vite@latest proyecto-waza

    Para comprobar la instalación, se ingresa a la carpeta:
        -cd proyecto-waza
        -npm run dev

    Para salir de la terminal, se presionan las teclas Ctrl+C

## 📦 Instalar dependencias

    Si descargas el proyecto, primero instala los módulos base:
    -npm install

    Luego, instala las librerías adicionales utilizadas (Router y Alertas):
    -npm install react-router-dom
    -npm install sweetalert2

## ▶️ Ejecutar en modo desarrollo

    -npm run dev

    De este modo, la aplicación queda disponible en: 
    
    http://localhost:5173/

## 🖼 Recursos utilizados

    A diferencia de la estructura tradicional, en este proyecto Vite, los recursos estáticos públicos están ubicados en la carpeta public:

        /public/store/Imagenes
        /public/store/Videos
## 👤 Autores

    Proyecto desarrollado por el grupo WAZA: 

        -Natalia Aytia
        -Hans Carvajal
        -Camilo Zurita

    para el estudio de danza Identidades.

# React + Vite

This template provides a minimal setup to get React working in Vite with HMR and some ESLint rules.

Currently, two official plugins are available:

- [@vitejs/plugin-react](https://github.com/vitejs/vite-plugin-react/blob/main/packages/plugin-react/README.md) uses [Babel](https://babeljs.io/) for Fast Refresh
- [@vitejs/plugin-react-swc](https://github.com/vitejs/vite-plugin-react-swc) uses [SWC](https://swc.rs/) for Fast Refresh