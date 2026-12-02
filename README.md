# Programación – Java

Repositorio de la asignatura de Programación. Aquí se irán publicando los ejercicios realizados en clase, soluciones de ejercicios, ejemplos de código y proyectos relacionados con los contenidos de la asignatura.

Cada proyecto es independiente y está preparado para utilizarse desde Eclipse.

## 1. Clonar el repositorio

Este procedimiento solamente debe realizarse la primera vez.

1. Abrir Eclipse.
2. Acceder a `File → Import`.
3. Seleccionar `Git → Projects from Git`.
4. Seleccionar `Clone URI`.
5. Introducir la siguiente dirección en el campo URI:

   ```text
   https://github.com/enekohernando-arangoya/Programacion-Java.git
   ```

6. Pulsar `Next`. No es necesario introducir credenciales, ya que el repositorio es público.
7. Seleccionar la rama `main`.
8. Seleccionar la ubicación del ordenador en la que se quiere guardar el repositorio. Recordad esta ubicación, ya que será necesaria para importar nuevos proyectos.
9. Seleccionar `Import existing Eclipse projects`.
10. Seleccionar los proyectos que se quieran importar y pulsar `Finish`.

Una vez terminado el proceso, los proyectos aparecerán en el Package Explorer de Eclipse.

## 2. Actualizar el repositorio (Pull)

A lo largo del curso se añadirán nuevos proyectos y se modificarán algunos de los existentes.

Para descargar estos cambios:

1. Abrir Eclipse.
2. Hacer clic derecho sobre cualquiera de los proyectos pertenecientes al repositorio.
3. Seleccionar `Team → Pull`.
4. Esperar a que termine el proceso de actualización.

No es necesario volver a clonar el repositorio cada vez que se publique contenido nuevo.

**Importante:** realizar un Pull descarga todos los cambios del repositorio, pero los proyectos nuevos no tienen por qué aparecer automáticamente en Eclipse. Para abrirlos, será necesario importarlos siguiendo los pasos del siguiente apartado.

## 3. Importar nuevos proyectos

Cuando se publique un nuevo proyecto en el repositorio, después de realizar el Pull:

1. Acceder a `File → Import`.
2. Seleccionar `General → Existing Projects into Workspace`.
3. Pulsar `Next`.
4. En `Select root directory`, pulsar `Browse`.
5. Seleccionar la carpeta del repositorio Git que se clonó inicialmente (`Programacion-Java`).
6. Seleccionar los nuevos proyectos que se quieran importar.
7. Dejar desmarcada la opción `Copy projects into workspace`.
8. Pulsar `Finish`.

Los nuevos proyectos aparecerán en el Package Explorer y podrán ejecutarse y consultarse de manera independiente.

Es importante no copiar los proyectos al workspace, ya que queremos trabajar directamente sobre los archivos del repositorio Git para poder recibir futuras actualizaciones.

## 4. Organizar los proyectos en Eclipse (opcional)

Para evitar tener todos los proyectos mezclados con los de otras asignaturas, se recomienda utilizar los Working Sets de Eclipse.

1. Abrir el menú superior del Package Explorer.
2. Seleccionar `Top Level Elements → Working Sets`.
3. Seleccionar `Configure Working Sets`.
4. Crear un nuevo Working Set de tipo Java.
5. Asignarle el nombre `Programacion-Java`.
6. Añadir los proyectos del repositorio.

Al importar nuevos proyectos, también se podrán añadir a este grupo.

## 5. Requisitos

- Eclipse IDE for Java Developers.
- JDK 21.
- EGit (integración de Git en Eclipse).
- Conexión a Internet para descargar las actualizaciones.

## 6. Consideraciones

- Este repositorio está destinado a la consulta de material de la asignatura.
- Cada proyecto puede contener ejercicios, ejemplos o soluciones independientes.
- Se recomienda realizar un Pull antes de comenzar cada clase para disponer del contenido actualizado.
- Si se quiere modificar un ejercicio para practicar, se recomienda hacerlo en un proyecto independiente para evitar conflictos con futuras actualizaciones.
- Las entregas de la asignatura deberán realizarse por los medios indicados por el profesor.

## Resumen

| Acción | Procedimiento |
|---|---|
| Descargar el repositorio por primera vez | File → Import → Git → Projects from Git |
| Descargar actualizaciones | Team → Pull |
| Abrir un proyecto nuevo | File → Import → General → Existing Projects into Workspace |
| Organizar los proyectos | Working Sets |

**Recordad: solamente hay que clonar el repositorio una vez. A partir de ese momento, bastará con hacer Pull e importar los nuevos proyectos cuando sea necesario.**
