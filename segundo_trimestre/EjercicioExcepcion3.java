package segundo_trimestre;
// Paquete al que pertenece la clase

public class EjercicioExcepcion3 {
    // Definición de la clase

    public static void main(String[] args) {
        // Método principal

        try {
            // Bloque donde se coloca el código que puede generar excepciones

            final int TAM = -3;
            // Se declara una constante que representa el tamaño del array
            // En este caso es negativa, lo cual provocará una excepción

            int[] tabla = new int[TAM];
            // Intento de crear un array con tamaño negativo
            // Esto lanza automáticamente una NegativeArraySizeException

            for (int i = 0; i < TAM; i++) {
                // Este bucle nunca llega a ejecutarse
                // porque la excepción ocurre al crear el array

                tabla[i] = i;
            }

            for (int i : tabla) {
                // Bucle for-each para recorrer el array

                System.out.println(i);
            }

        } catch (NegativeArraySizeException nase) {
            // Captura la excepción específica cuando el tamaño del array es negativo

            System.out.println("El tamaño del array no puede ser negativo");
            // Mensaje de error específico

        } catch (Exception e) {
            // Captura cualquier otra excepción no prevista

            System.out.println("Error desconocido");
            // Mensaje genérico de error

        } finally {
            // Bloque que se ejecuta siempre, haya excepción o no

            System.out.println("Fin del programa");
            // Mensaje final del programa
        }
    }
}
