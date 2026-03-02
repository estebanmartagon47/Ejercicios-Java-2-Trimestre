package segundo_trimestre;

import java.awt.Button;
import java.awt.Color;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.TextField;

public class ejercico3 {

    // ================================
    // 1️⃣ DECLARACIÓN DE COMPONENTES
    // ================================

    Frame ventana = new Frame("Ejercicio 3");

    Label lblcelsius = new Label("Celsius");
    Label lblfaren = new Label("Fahrenheit");

    // Campos de texto (5 columnas de ancho)
    TextField txtNumero = new TextField(5);
    TextField txtNumero2 = new TextField(5);

    Button btnCaF = new Button("Celsius a Fahrenheit");
    Button btnFaC = new Button("Fahrenheit a Celsius");

    // ================================
    // 2️⃣ CONSTRUCTOR
    // ================================
    public ejercico3() {

        // Establecer la distribución:
        // GridLayout con 3 filas y 2 columnas
        ventana.setLayout(new GridLayout(3, 2));

        // Tamaño de la ventana (ancho x alto)
        ventana.setSize(500, 200);

        // Color de fondo azul
        ventana.setBackground(Color.blue);

        // No permitir redimensionar la ventana
        ventana.setResizable(false);

        // Centrar la ventana en la pantalla
        ventana.setLocationRelativeTo(null);

        // ================================
        // 3️⃣ AÑADIR COMPONENTES
        // ================================

        ventana.add(lblcelsius);
        ventana.add(txtNumero);

        ventana.add(lblfaren);
        ventana.add(txtNumero2);

        ventana.add(btnCaF);
        ventana.add(btnFaC);

        // Hacer visible la ventana
        ventana.setVisible(true);
    }

    // ================================
    // 4️⃣ MÉTODO MAIN
    // ================================
    public static void main(String[] args) {
        new ejercico3();
    }
}
