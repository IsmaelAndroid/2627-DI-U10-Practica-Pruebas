# DI · 2.º DAM · Unidad 10 · Práctica: caza el fallo

**IES Rafael Alberti · Desarrollo de Interfaces · RA8**

Aquí hay tres apps con pruebas que no sirven: dicen que todo va bien aunque la app esté rota. Vas a arreglar **las mismas 5 cosas en 3 niveles**, cada vez con menos ayuda. Dura **1 hora**.

📘 **Sigue la guía: [`GUIA.pdf`](GUIA.pdf).** Teoría: <https://revilofe.github.io/section6/u10/>

| Nivel | Fichero | Qué te da el comentario | Tiempo |
|---|---|---|---|
| 🟢 Verde | `Nivel1Verde.kt` | La solución: copia, pega y mira qué cambia | 10 min |
| 🟡 Amarillo | `Nivel2Amarillo.kt` | Los pasos para hacerlo | 15 min |
| 🔴 Rojo | `Nivel3Rojo.kt` | Solo pistas: el código lo escribes tú a mano | 20 min |

Los tres están en `app/src/main/java/es/dam/pruebas/`. No hay que tocar nada más.

## Los 5 conceptos

1. **Unitaria**: prueba una pieza sola, justo en el límite.
2. **Regresión**: compara la salida de ahora con una buena guardada.
3. **Volumen**: muchos datos y un límite de tiempo.
4. **Seguridad**: la app no guarda contraseñas a la vista.
5. **Informe**: sale de los resultados reales, también los malos.

**Una prueba sirve si pasa con la app buena y falla con la rota.** Eso es lo que mira el **Comprobador**, arriba en cada pestaña.

## Empezar

1. En esta página: **Code → Download ZIP**, y descomprímelo en una carpeta con la ruta corta (por ejemplo, `C:\DI`).
2. En Android Studio: **File → Open** y elige la carpeta descomprimida.
3. Espera a que termine de cargar y pulsa **Ejecutar**.

> La primera vez descarga librerías y puede tardar varios minutos. Ábrelo antes de empezar a contar la hora.

## Entrega

Un **PDF** en la tarea de Moodle, con la plantilla de siempre: [`ENTREGA.md`](ENTREGA.md). Nombre: `DI-U10-Apellido1-Nombre.pdf`.

Solo se valora **que la entregues**. Si algún punto no te sale, entrégala igual.
