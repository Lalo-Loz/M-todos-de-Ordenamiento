# Métodos de Ordenamiento en Java (QuickSort y ShellSort)

Implementación de los algoritmos de ordenamiento **QuickSort** y **ShellSort** en Java, desarrollada para la materia **AED-1026 Estructura de Datos (Unidad 5)** en el Instituto Tecnológico Superior de Xalapa.

## Estructura del proyecto
* `src/Metodos_de_ordenamiento/QuickSort.java`: Implementación recursiva del ordenamiento rápido mediante particiones y pivote.
* `src/Metodos_de_ordenamiento/ShellSort.java`: Implementación del ordenamiento por inserción con reducción progresiva de intervalos (*gaps*).

## Requisitos
* Tener instalado **Java JDK** (versión 8 o superior).
* Tener **Git** instalado.

## Cómo clonar, compilar y ejecutar

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com<tu-usuario>/<nombre-repositorio>.git
   cd <nombre-repositorio>
   ```

2. **Compilar los archivos fuente:**
   ```bash
   javac -d bin src/Metodos_de_ordenamiento/*.java
   ```

3. **Ejecutar QuickSort:**
   ```bash
   java -cp bin Metodos_de_ordenamiento.QuickSort
   ```

4. **Ejecutar ShellSort:**
   ```bash
   java -cp bin Metodos_de_ordenamiento.ShellSort
   ```
