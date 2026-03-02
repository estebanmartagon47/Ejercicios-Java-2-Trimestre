package segundo_trimestre;
// Paquete al que pertenece la clase

import java.util.InputMismatchException;
import java.util.Scanner;
// Importación de clases necesarias para leer datos por teclado y gestionar excepciones

public class EjercicioExcepcion2 {
    // Definición de la clase

    public static void main(String[] args) {
        // Método principal

        Scanner teclado = new Scanner(System.in);
        // Se crea un objeto Scanner para leer datos desde el teclado

        int num, cuadrado;
        // Declaración de variables enteras

        System.out.println("Ingrese un valor entero");
        // Mensaje para pedir un número al usuario

        try {
            // Bloque que puede generar una excepción

            num = teclado.nextInt();
            // Lee un número entero introducido por el usuario
            // Si el usuario introduce algo que no sea un entero, se lanza InputMismatchException

            cuadrado = num * num;
            // Calcula el cuadrado del número

            System.out.println("El cuadrado de " + num + " es " + cuadrado);
            // Muestra el resultado por pantalla

        } catch (InputMismatchException ime) {
            // Captura el error cuando la entrada no es un entero

            System.err.println("No se ha introducido un entero");
            // Mensaje de error específico

        } catch (Exception e) {
            // Captura cualquier otra excepción no prevista

            System.out.println("Error desconocido");
            // Mensaje genérico de error

        } finally {
            // Bloque que se ejecuta siempre, ocurra o no una excepción

            teclado.close();
            // Se cierra el Scanner para liberar recursos

            System.out.println("Fin del programa");
            // Mensaje final del programa
        }
    }
}
