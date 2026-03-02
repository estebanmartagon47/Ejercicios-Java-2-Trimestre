package segundo_trimestre;

// Importamos las clases necesarias de AWT
import java.awt.Button;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

public class AwtGridBagLayout {

    // Constructor: aquí se crea toda la ventana
    public AwtGridBagLayout() {

        // =========================
        // 1. CREAR EL CONTENEDOR
        // =========================

        // Creamos la ventana principal
        Frame ventana = new Frame("Ejemplo GridBagLayout");

        // =========================
        // 2. CREAR LOS COMPONENTES
        // =========================

        Button btnBoton0 = new Button("Botón 0");
        Button btnBoton1 = new Button("Botón 1");
        Button btnBoton2 = new Button("Botón 2");
        Button btnBoton3 = new Button("Botón 3");
        Button btnBoton4 = new Button("Botón 4");
        Button btnBoton5 = new Button("Botón 5");
        Button btnBoton6 = new Button("Botón 6");
        Button btnBoton7 = new Button("Botón 7");
        Button btnBoton8 = new Button("Botón 8");
        Button btnBoton9 = new Button("Botón 9");

        // =========================
        // 3. CREAR EL LAYOUT
        // =========================

        // GridBagLayout se encarga de organizar los componentes
        GridBagLayout gridbag = new GridBagLayout();

        // GridBagConstraints define las reglas de cada componente
        GridBagConstraints gbc = new GridBagConstraints();

        // Asignamos el layout a la ventana
        ventana.setLayout(gridbag);

        // =========================
        // 4. REGLAS GENERALES
        // =========================

        // Los componentes se estiran en horizontal y vertical
        gbc.fill = GridBagConstraints.BOTH;

        // Los componentes pueden crecer horizontalmente
        gbc.weightx = 1.0;

        // =========================
        // 5. AÑADIR COMPONENTES
        // =========================

        // --- Botón 0 ---
        // Ocupa una columna
        gridbag.setConstraints(btnBoton0, gbc);
        ventana.add(btnBoton0);

        // --- Botón 1 ---
        gridbag.setConstraints(btnBoton1, gbc);
        ventana.add(btnBoton1);

        // --- Botón 2 ---
        gridbag.setConstraints(btnBoton2, gbc);
        ventana.add(btnBoton2);

        // --- Botón 3 ---
        // Ocupa el espacio restante de la fila
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gridbag.setConstraints(btnBoton3, gbc);
        ventana.add(btnBoton3);

        // --- Botón 4 ---
        // Comienza nueva fila
        gbc.gridwidth = 1;
        gridbag.setConstraints(btnBoton4, gbc);
        ventana.add(btnBoton4);

        // --- Botón 5 ---
        // Ocupa columnas relativas (antes del último)
        gbc.gridwidth = GridBagConstraints.RELATIVE;
        gridbag.setConstraints(btnBoton5, gbc);
        ventana.add(btnBoton5);

        // --- Botón 6 ---
        // Ocupa lo que queda de la fila
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gridbag.setConstraints(btnBoton6, gbc);
        ventana.add(btnBoton6);

        // --- Botón 7 ---
        // Ocupa 1 columna y 2 filas
        gbc.gridwidth = 1;
        gbc.gridheight = 2;

        // Puede crecer verticalmente
        gbc.weighty = 1.0;

        gridbag.setConstraints(btnBoton7, gbc);
        ventana.add(btnBoton7);

        // --- Botón 8 ---
        // Restablecemos valores
        gbc.gridheight = 1;
        gbc.weighty = 0.0;
        gbc.gridwidth = GridBagConstraints.REMAINDER;

        gridbag.setConstraints(btnBoton8, gbc);
        ventana.add(btnBoton8);

        // --- Botón 9 ---
        gridbag.setConstraints(btnBoton9, gbc);
        ventana.add(btnBoton9);

        // =========================
        // 6. PROPIEDADES DE VENTANA
        // =========================

        ventana.setSize(400, 300);        // Tamaño de la ventana
        ventana.setLocationRelativeTo(null); // Centrar ventana
        ventana.setVisible(true);         // Hacer visible
    }

    // Método principal
    public static void main(String[] args) {
        new AwtGridBagLayout();
    }
}
