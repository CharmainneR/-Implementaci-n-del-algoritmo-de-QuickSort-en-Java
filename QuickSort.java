import java.util.Arrays;
import java.util.Random;

/**
 * Implementación del algoritmo QuickSort en Java
 * Incluye múltiples escenarios de prueba y medición de tiempos
 */
public class QuickSort {

    // ─────────────────────────────────────────────
    // 1. QuickSort clásico (pivote = último elemento)
    // ─────────────────────────────────────────────
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    // ─────────────────────────────────────────────
    // 2. QuickSort con pivote aleatorio (mejor caso promedio)
    // ─────────────────────────────────────────────
    private static final Random rand = new Random(42);

    public static void quickSortRandom(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partitionRandom(arr, low, high);
            quickSortRandom(arr, low, pi - 1);
            quickSortRandom(arr, pi + 1, high);
        }
    }

    private static int partitionRandom(int[] arr, int low, int high) {
        int randomIdx = low + rand.nextInt(high - low + 1);
        int temp = arr[randomIdx];
        arr[randomIdx] = arr[high];
        arr[high] = temp;
        return partition(arr, low, high);
    }

    // ─────────────────────────────────────────────
    // 3. Utilidades
    // ─────────────────────────────────────────────
    public static int[] generateRandom(int size) {
        int[] arr = new int[size];
        Random r = new Random(99);
        for (int i = 0; i < size; i++) arr[i] = r.nextInt(100_000);
        return arr;
    }

    public static int[] generateSorted(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) arr[i] = i;
        return arr;
    }

    public static int[] generateReverseSorted(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) arr[i] = size - i;
        return arr;
    }

    public static int[] generateAllEqual(int size) {
        int[] arr = new int[size];
        Arrays.fill(arr, 42);
        return arr;
    }

    // ─────────────────────────────────────────────
    // 4. Main – prueba de escenarios
    // ─────────────────────────────────────────────
    public static void main(String[] args) {
        int[] sizes = {1_000, 5_000, 10_000, 50_000, 100_000};

        System.out.printf("%-20s %-12s %-15s %-15s %-15s%n",
                "Escenario", "N", "Clásico (ms)", "Aleatorio (ms)", "Arrays.sort (ms)");
        System.out.println("=".repeat(80));

        String[] scenarios = {"Aleatorio", "Ordenado", "Inverso", "Iguales"};

        for (String scenario : scenarios) {
            for (int n : sizes) {
                int[] base;
                switch (scenario) {
                    case "Ordenado" -> base = generateSorted(n);
                    case "Inverso"  -> base = generateReverseSorted(n);
                    case "Iguales"  -> base = generateAllEqual(n);
                    default         -> base = generateRandom(n);
                }

                // Copia para cada variante
                int[] a1 = Arrays.copyOf(base, base.length);
                int[] a2 = Arrays.copyOf(base, base.length);
                int[] a3 = Arrays.copyOf(base, base.length);

                // QuickSort clásico
                long t1 = System.nanoTime();
                quickSort(a1, 0, a1.length - 1);
                long classicMs = (System.nanoTime() - t1) / 1_000_000;

                // QuickSort aleatorio
                long t2 = System.nanoTime();
                quickSortRandom(a2, 0, a2.length - 1);
                long randomMs = (System.nanoTime() - t2) / 1_000_000;

                // Arrays.sort (referencia)
                long t3 = System.nanoTime();
                Arrays.sort(a3);
                long javaMs = (System.nanoTime() - t3) / 1_000_000;

                System.out.printf("%-20s %-12d %-15d %-15d %-15d%n",
                        scenario, n, classicMs, randomMs, javaMs);
            }
            System.out.println("-".repeat(80));
        }

        // Verificación de corrección
        System.out.println("\n=== Verificación de Corrección ===");
        int[] test = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Original : " + Arrays.toString(test));
        quickSort(test, 0, test.length - 1);
        System.out.println("Ordenado : " + Arrays.toString(test));
    }
}
