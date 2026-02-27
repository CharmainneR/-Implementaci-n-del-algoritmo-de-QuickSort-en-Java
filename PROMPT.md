# Prompt usado con ChatGPT para generar el código QuickSort

## Contexto del proyecto

Este archivo documenta el prompt (instrucción) utilizado con un modelo de lenguaje (ChatGPT / Claude) para generar la implementación del algoritmo QuickSort en Java, incluyendo múltiples escenarios de prueba y medición de rendimiento.

---

## Prompt utilizado

```
Necesito implementar el algoritmo QuickSort en Java para una entrega universitaria.
Por favor genera un archivo .java completo con los siguientes requisitos:

1. Implementar QuickSort clásico con pivote = último elemento, con métodos
   quickSort(int[] arr, int low, int high) y partition(int[] arr, int low, int high).

2. Implementar una variante con pivote aleatorio (quickSortRandom) para evitar
   el peor caso en arreglos ya ordenados.

3. Incluir métodos utilitarios para generar arreglos de prueba:
   - generateRandom(int size): arreglo con valores aleatorios
   - generateSorted(int size): arreglo ordenado ascendentemente
   - generateReverseSorted(int size): arreglo en orden descendente
   - generateAllEqual(int size): arreglo con todos los elementos iguales

4. En el método main, probar los siguientes escenarios para N = 1000, 5000, 10000,
   50000 y 100000 elementos:
   - Arreglo aleatorio
   - Arreglo ordenado (peor caso clásico)
   - Arreglo invertido (peor caso clásico)
   - Arreglo con todos los valores iguales

5. Medir y mostrar el tiempo de ejecución en milisegundos para cada combinación
   de escenario y N, comparando: QuickSort clásico, QuickSort con pivote aleatorio
   y Arrays.sort de Java (como referencia).

6. Mostrar los resultados en una tabla formateada en consola.

7. Añadir una verificación de corrección al final con un arreglo pequeño de ejemplo.

El código debe estar bien comentado, usar Java estándar (sin dependencias externas)
y compilar con Java 17+.
```

---

## Descripción del código generado

### `QuickSort.java`

| Sección | Descripción |
|---|---|
| `quickSort()` | Implementación recursiva clásica. Pivote = último elemento |
| `partition()` | Esquema de Lomuto: reorganiza elementos alrededor del pivote |
| `quickSortRandom()` | Variante que elige el pivote aleatoriamente antes de particionar |
| `generateRandom()` | Genera arreglo con `Random.nextInt(100000)` |
| `generateSorted()` | Genera `[0, 1, 2, ..., n-1]` |
| `generateReverseSorted()` | Genera `[n, n-1, ..., 1]` |
| `generateAllEqual()` | Llena el arreglo con el valor 42 |
| `main()` | Ejecuta todos los escenarios, mide tiempos y verifica corrección |

### Escenarios evaluados

- **Arreglo Aleatorio** → O(n log n) esperado en todos los casos  
- **Arreglo Ordenado** → O(n²) para QuickSort clásico; StackOverflow para N grande  
- **Arreglo Inverso** → O(n²) para QuickSort clásico; StackOverflow para N grande  
- **Todos iguales** → O(n²) para QuickSort clásico con todos los elementos iguales  

### Conclusión principal

El QuickSort con **pivote aleatorio** evita el peor caso O(n²) en los escenarios
ordenados/inversos/iguales, manteniéndose eficiente para todos los tamaños de N probados.

---

## Archivos del repositorio

| Archivo | Contenido |
|---|---|
| `QuickSort.java` | Implementación completa del algoritmo con pruebas |
| `QuickSort_Graficas.pdf` | Gráficas de rendimiento por escenario generadas con Python/matplotlib |
| `PROMPT.md` | Este archivo – documenta el prompt usado para generar el código |
