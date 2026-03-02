package segundo_trimestre; 
// Paquete al que pertenece la clase

public class EjercicioExcepcion {
    // Definición de la clase principal

    public static void main(String[] args) {
        // Método principal: punto de entrada del programa

        try {
            // Bloque donde se coloca el código que puede generar una excepción

            Object tabla[] = new String[3];
            // Se crea un array de tipo Object, pero realmente se instancia como un array de String
            // Esto es válido porque String hereda de Object

        } catch (ArrayStoreException e) {
            // Este bloque captura errores de tipo ArrayStoreException
            // Ocurre cuando se intenta guardar un objeto de un tipo incompatible en un array

            System.err.println("Asignación de tipos incorrecta");
            // Mensaje de error enviado por la salida de errores estándar

        } catch (Exception e) {
            // Captura cualquier otra excepción no prevista anteriormente

            System.err.println("Error desconocido");
            // Mensaje genérico para errores no específicos

        } finally {
            // Bloque que se ejecuta siempre, haya excepción o no

            System.out.println("Fin del programa");
            // Mensaje final indicando que el programa ha terminado
        }
    }
}

