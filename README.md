# Calculadora de notas

Proyecto colaborativo de la asignatura Introducción a la Ingeniería de Software de la Universidad de Cartagena.

## Objetivo

Desarrollar una aplicación de consola en Java para calcular resultados académicos y practicar el trabajo colaborativo mediante Git y GitHub.

## Integrantes y responsabilidades

| Integrante | Rol | Funcionalidades |
|---|---|---|
| Alberto Luigi Andreini Noguera | Integrador y desarrollador | Promedio de tres notas y verificación de aprobación |
| Robert Raul Meza Acuña | Desarrollador 2 | Cálculo de la nota necesaria para aprobar |
| Camilo Figueroa Suarez | Desarrollador 3 | Clasificación del desempeño |

## Funcionalidades

1. Calcular el promedio de tres notas con el mismo peso.
2. Verificar si un promedio alcanza la nota mínima ingresada.
3. Calcular la nota necesaria en una evaluación pendiente.
4. Clasificar el desempeño académico.
5. Salir del programa.

Las notas deben estar entre 0 y 5.

### Nota necesaria para aprobar

La nota actual representa el promedio de las evaluaciones ya realizadas.

El porcentaje faltante representa el peso de la evaluación pendiente. Por ejemplo, para un 40 %, se ingresa 40.

El programa informa cuando una nota de cero es suficiente o cuando la nota requerida supera cinco.

### Clasificación del desempeño

Los rangos acordados por el equipo son:

| Nota | Desempeño |
|---|---|
| Desde 0 hasta menos de 3 | Bajo |
| Desde 3 hasta menos de 4 | Básico |
| Desde 4 hasta menos de 4.5 | Alto |
| Desde 4.5 hasta 5 | Superior |

## Herramientas utilizadas

- Java JDK.
- Apache NetBeans.
- Apache Ant.
- Git.
- GitHub.

## Organización del código

Los archivos se encuentran en:
CalculadoraNotas/src/calculadoranotas/

| Clase | Responsabilidad |
|---|---|
| Main.java | Inicia la aplicación |
| CalculadoraNotas.java | Contiene los métodos de cálculo |
| CalculadoraNotasCli.java | Muestra el menú, solicita datos y presenta resultados |

## Instrucciones de ejecución

1. Clonar el repositorio:

   ```bash
   git clone https://github.com/aandreinin-dev/calculadora-notas-equipo.git
   ```

2. Abrir NetBeans.
3. Seleccionar File > Open Project.
4. Abrir la carpeta CalculadoraNotas dentro del repositorio descargado.
5. Comprobar que el JDK seleccionado sea compatible con la versión configurada en el proyecto.
6. Verificar que la clase principal sea calculadoranotas.Main.
7. Ejecutar el proyecto con F6.
8. Seleccionar una opción del menú e ingresar los datos solicitados.

### Entrada de números

El separador decimal depende de la configuración regional del equipo: puede ser punto o coma.

El programa espera entradas numéricas. Ingresar letras donde se solicita un número puede finalizar la ejecución con un error de lectura.

## Trabajo colaborativo

Se utilizó un repositorio compartido y una rama por funcionalidad.

| Rama | Funcionalidad | Responsable |
|---|---|---|
| feature/calcular-promedio | Promedio de tres notas | Alberto Luigi Andreini Noguera |
| feature/verificar-aprobacion | Aprobación o reprobación | Alberto Luigi Andreini Noguera |
| feature/calcular-nota-necesaria | Nota necesaria para aprobar | Robert Raul Meza Acuña |
| feature/clasificar-desempeno | Clasificación del desempeño | Camilo Figueroa Suarez |

Cada funcionalidad pasó por un Pull Request, revisión de otro integrante, aprobación y merge hacia main. Después se eliminaron las ramas remotas de las funcionalidades.

También se utilizó chore/estructura-base para preparar las clases y el menú.

La rama main se configuró para exigir Pull Requests y al menos una aprobación.

## Evidencias del proceso

Los Pull Requests, comentarios, aprobaciones y merges pueden consultarse en:

https://github.com/aandreinin-dev/calculadora-notas-equipo/pulls?q=is%3Apr+is%3Aclosed

El historial local puede visualizarse con:

```bash
git log --oneline --graph --decorate --all
```

Las capturas de colaboradores, ramas, revisiones, aprobaciones, merges, historial y ejecución se recopilan como evidencias de la entrega.