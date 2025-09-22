import java.util.Arrays;
import java.util.Random;

public class Main {

    /**
     * Implementa el algoritmo de Ordenamiento de Burbuja (Bubble Sort).
     * Itera sobre el arreglo, comparando y swappeando elementos adyacentes
     * hasta que el arreglo esté completamente ordenado.
     */
    public static void ordenamientoBurbuja(int[] arr) {
        int n = arr.length;
        int temp;
        // Dos bucles anidados para recorrer el arreglo
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Intercambio (swap) si el elemento actual es mayor que el siguiente
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    /**
     * 3. Se implementa la funcion: Búsqueda Lineal.
     * Recorre el arreglo elemento por elemento hasta encontrar el valor.
     */
    public static int[] busquedaLineal(int[] arr, int valor) {
        int comparaciones = 0;
        for (int i = 0; i < arr.length; i++) {
            comparaciones++; // Se cuenta la comparación en cada iteración
            if (arr[i] == valor) {
                // [índice, total_comparaciones]
                return new int[]{i, comparaciones};
            }
        }
        // Si no se encuentra: [-1, total_comparaciones]
        return new int[]{-1, comparaciones};
    }

    /**
     * 3. Se implementa la funcion: Búsqueda Binaria.
     * Requiere que el arreglo esté ordenado.
     */
    public static int[] busquedaBinaria(int[] arr, int valor) {
        int comparaciones = 0;
        int inicio = 0;
        int fin = arr.length - 1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;

            // Primera comparación: ¿Encontramos el valor?
            comparaciones++;
            if (arr[medio] == valor) {
                // [índice, total_comparaciones]
                return new int[]{medio, comparaciones};
            }

            // Segunda comparación: ¿Está en la mitad derecha o izquierda?
            comparaciones++;
            if (arr[medio] < valor) {
                inicio = medio + 1; // Buscar en la mitad derecha
            } else {
                fin = medio - 1;   // Buscar en la mitad izquierda
            }
        }
        // Si no se encuentra: [-1, total_comparaciones]
        return new int[]{-1, comparaciones};
    }

    public static void main(String[] args) {
        // 2. Generar un arreglo de 20 números enteros aleatorios
        int tamanio = 20;
        int rangomax = 100;
        int[] arreglo = new int[tamanio];
        Random random = new Random();

        for (int i = 0; i < tamanio; i++) {
            arreglo[i] = random.nextInt(rangomax) + 1; // Números entre 1 y 100
        }

        //(ChatGPT ayuda con esto jiji) pa que se viera mejor
        // Se muestra el arreglo original
        System.out.println("--- Arreglo Original (Aleatorio) ---");
        System.out.println(Arrays.toString(arreglo));
        System.out.println("Tamaño del arreglo: " + tamanio);
        System.out.println("------------------------------------");

        // Ordenar el arreglo para la Búsqueda Binaria
        // Importante: La búsqueda binaria requiere un arreglo ordenado.
        int[] arregloOrdenado = Arrays.copyOf(arreglo, tamanio);

        //Usamos el metodo de Ordenamiento de Burbuja visto en clase
        ordenamientoBurbuja(arregloOrdenado);

        System.out.println("\n--- Arreglo Ordenado (Burbuja) para Búsqueda Binaria ---");
        System.out.println(Arrays.toString(arregloOrdenado));
        System.out.println("----------------------------------------------------------");


        // 4. Probar con un número que sí esté y otro que no esté
        // Usaremos el primer elemento del arreglo aleatorio para la prueba "encontrado"
        int valorEncontrado = arreglo[0];
        // Usamos un número muy alto para asegurar que no está
        int valorNoEncontrado = rangomax + 10;

        System.out.println("\n==============================================");
        System.out.println("1. PRUEBA DE BÚSQUEDA: VALOR ENCONTRADO (" + valorEncontrado + ")");
        System.out.println("==============================================");

        // --- Prueba de Búsqueda Lineal ---
        int[] resultadoLinealEncontrado = busquedaLineal(arreglo, valorEncontrado);
        mostrarResultado("LINEAL", valorEncontrado, resultadoLinealEncontrado);

        // --- Prueba de Búsqueda Binaria ---
        int[] resultadoBinariaEncontrado = busquedaBinaria(arregloOrdenado, valorEncontrado);
        mostrarResultado("BINARIA", valorEncontrado, resultadoBinariaEncontrado);

        System.out.println("\n==============================================");
        System.out.println("2. PRUEBA DE BÚSQUEDA: VALOR NO ENCONTRADO (" + valorNoEncontrado + ")");
        System.out.println("==============================================");

        // --- Prueba de Búsqueda Lineal (No encontrado) ---
        int[] resultadoLinealNoEncontrado = busquedaLineal(arreglo, valorNoEncontrado);
        mostrarResultado("LINEAL", valorNoEncontrado, resultadoLinealNoEncontrado);

        // --- Prueba de Búsqueda Binaria (No encontrado) ---
        int[] resultadoBinariaNoEncontrado = busquedaBinaria(arregloOrdenado, valorNoEncontrado);
        mostrarResultado("BINARIA", valorNoEncontrado, resultadoBinariaNoEncontrado);
    }

    /**
     * Muestra el resultado de las búsquedas. (ChatGPT ayuda con esto jiji x2) pa que se viera mejor
     */
    public static void mostrarResultado(String tipo, int valor, int[] resultado) {
        int indice = resultado[0];
        int comparaciones = resultado[1];

        System.out.print("\n-> Búsqueda " + tipo + " para el valor " + valor + ": ");
        if (indice != -1) {
            System.out.println("✅ ENCONTRADO en el índice: " + indice);
        } else {
            System.out.println("❌ NO ENCONTRADO");
        }
        // Mostrar cuántas comparaciones hace cada algoritmo.
        System.out.println("   (Comparaciones realizadas: " + comparaciones + ")");
    }
}