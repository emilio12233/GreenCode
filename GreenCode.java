
public class GreenCode {

    public static void main(String[] args) {

        // Tamaños de los arrays
        int[] tamaños = {1000, 10000, 100000, 1000000};

        // Recorremos los cuatro tamaños
        for (int tamaño : tamaños) {

            // Creamos el array
            int[] numeros = new int[tamaño];

            // Rellenamos el array con números ordenados
            for (int i = 0; i < numeros.length; i++) {
                numeros[i] = i;
            }

            // Buscamos el último elemento del array
            int buscado = tamaño - 1;

            int repeticiones = 100;

            long tiempoTotalLineal = 0;
            long tiempoTotalBinaria = 0;

            int comparacionesLineal = 0;
            int comparacionesBinaria = 0;

            // Calentamiento de Java
            for (int i = 0; i < 20; i++) {
                busquedaLineal(numeros, buscado);
                busquedaBinaria(numeros, buscado);
            }

            // Realizamos las 100 mediciones
            for (int i = 0; i < repeticiones; i++) {

                // Búsqueda lineal
                long inicioLineal = System.nanoTime();

                comparacionesLineal = busquedaLineal(numeros, buscado);

                long finLineal = System.nanoTime();

                tiempoTotalLineal += finLineal - inicioLineal;

                // Búsqueda binaria
                long inicioBinaria = System.nanoTime();

                comparacionesBinaria = busquedaBinaria(numeros, buscado);

                long finBinaria = System.nanoTime();

                tiempoTotalBinaria += finBinaria - inicioBinaria;
            }

            // Calculamos los tiempos medios
            double mediaLineal = (double) tiempoTotalLineal / repeticiones;
            double mediaBinaria = (double) tiempoTotalBinaria / repeticiones;

            // Mostramos los resultados
            System.out.println("========================================");
            System.out.println("Tamaño del array: " + tamaño);
            System.out.println("Número buscado: " + buscado);
            System.out.println("Repeticiones: " + repeticiones);

            System.out.println("\nBÚSQUEDA LINEAL");
            System.out.println("Comparaciones: " + comparacionesLineal);
            System.out.println("Tiempo medio: " + mediaLineal + " ns");

            System.out.println("\nBÚSQUEDA BINARIA");
            System.out.println("Comparaciones: " + comparacionesBinaria);
            System.out.println("Tiempo medio: " + mediaBinaria + " ns");

            System.out.println("========================================");
            System.out.println();
        }
    }

    // Método de búsqueda lineal
    public static int busquedaLineal(int[] numeros, int buscado) {

        int comparaciones = 0;

        for (int i = 0; i < numeros.length; i++) {

            comparaciones++;

            if (numeros[i] == buscado) {
                return comparaciones;
            }
        }

        return comparaciones;
    }

    // Método de búsqueda binaria
    public static int busquedaBinaria(int[] numeros, int buscado) {

        int izquierda = 0;
        int derecha = numeros.length - 1;
        int comparaciones = 0;

        while (izquierda <= derecha) {

            int centro = (izquierda + derecha) / 2;

            comparaciones++;

            if (numeros[centro] == buscado) {
                return comparaciones;

            } else if (numeros[centro] < buscado) {
                izquierda = centro + 1;

            } else {
                derecha = centro - 1;
            }
        }

        return comparaciones;
    }
}
