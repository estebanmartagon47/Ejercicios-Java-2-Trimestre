package segundo_trimestre;

import java.awt.Button;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

/**
 * Calculadora simple usando AWT
 * - Operaciones: suma, resta, multiplicación, división
 * - Números 0-9
 * - Botón punto decimal
 * - Botón CE (borrar)
 * - Botón igual (=)
 */
public class Calculadora implements WindowListener, ActionListener {

    // -------------------------
    // Componentes de la ventana
    // -------------------------
    Frame ventana = new Frame("Mi Calculadora");
    TextField txtPantalla = new TextField(20); // pantalla de la calculadora

    // Botones numéricos
    Button btn0 = new Button("0");
    Button btn1 = new Button("1");
    Button btn2 = new Button("2");
    Button btn3 = new Button("3");
    Button btn4 = new Button("4");
    Button btn5 = new Button("5");
    Button btn6 = new Button("6");
    Button btn7 = new Button("7");
    Button btn8 = new Button("8");
    Button btn9 = new Button("9");

    // Botones de operaciones
    Button btnMas = new Button("+");
    Button btnMenos = new Button("-");
    Button btnMul = new Button("*");
    Button btnDiv = new Button("/");
    Button btnIgual = new Button("=");
    Button btnPunto = new Button(".");
    Button btnBorrar = new Button("CE");

    // -------------------------
    // Variables para cálculo
    // -------------------------
    double operador1 = 0, operador2 = 0; // operandos
    int operacion = -1; // 0: suma, 1: resta, 2: multiplicación, 3: división

    // -------------------------
    // Constructor
    // -------------------------
    public Calculadora() {

        // Configuración de ventana
        ventana.setLayout(new GridBagLayout());
        ventana.setSize(270, 220);
        ventana.addWindowListener(this);
        ventana.setResizable(false);
        ventana.setLocationRelativeTo(null);

        // GridBagConstraints para colocar los botones
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.BOTH;
        c.weightx = 1.0;
        c.weighty = 1.0;

        // -------------------------
        // Pantalla
        // -------------------------
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 4; // ocupa toda la fila
        txtPantalla.setEnabled(false); // solo lectura
        ventana.add(txtPantalla, c);

        c.gridwidth = 1; // reset para botones

        // -------------------------
        // Primera fila de botones
        // -------------------------
        addBoton(btnBorrar, c, 0, 1);
        addBoton(btnDiv, c, 1, 1);
        addBoton(btnMul, c, 2, 1);
        addBoton(btnMenos, c, 3, 1);

        // -------------------------
        // Segunda fila (7,8,9,+)
        // -------------------------
        addBoton(btn7, c, 0, 2);
        addBoton(btn8, c, 1, 2);
        addBoton(btn9, c, 2, 2);
        c.gridheight = 2; // botón + ocupa dos filas
        addBoton(btnMas, c, 3, 2);
        c.gridheight = 1;

        // -------------------------
        // Tercera fila (4,5,6)
        // -------------------------
        addBoton(btn4, c, 0, 3);
        addBoton(btn5, c, 1, 3);
        addBoton(btn6, c, 2, 3);

        // -------------------------
        // Cuarta fila (1,2,3)
        // -------------------------
        addBoton(btn1, c, 0, 4);
        addBoton(btn2, c, 1, 4);
        addBoton(btn3, c, 2, 4);

        // -------------------------
        // Quinta fila (0, ., =)
        // -------------------------
        c.gridwidth = 2; // 0 ocupa dos columnas
        addBoton(btn0, c, 0, 5);
        c.gridwidth = 1; 
        addBoton(btnPunto, c, 2, 5);

        c.gridheight = 2; // = ocupa dos filas
        addBoton(btnIgual, c, 3, 4);
        c.gridheight = 1;

        // Mostrar ventana
        ventana.setVisible(true);
    }

    /**
     * Método auxiliar para agregar un botón y asociar su ActionListener
     */
    private void addBoton(Button btn, GridBagConstraints c, int x, int y) {
        c.gridx = x;
        c.gridy = y;
        ventana.add(btn, c);
        btn.addActionListener(this);
    }

    // -------------------------
    // MAIN
    // -------------------------
    public static void main(String[] args) {
        new Calculadora();
    }

    // -------------------------
    // MÉTODOS DE WINDOWLISTENER
    // -------------------------
    @Override
    public void windowOpened(WindowEvent e) {}
    @Override
    public void windowClosing(WindowEvent e) { System.exit(0); } // Cerrar la ventana
    @Override
    public void windowClosed(WindowEvent e) {}
    @Override
    public void windowIconified(WindowEvent e) {}
    @Override
    public void windowDeiconified(WindowEvent e) {}
    @Override
    public void windowActivated(WindowEvent e) {}
    @Override
    public void windowDeactivated(WindowEvent e) {}

    // -------------------------
    // MÉTODO DE ACTIONLISTENER
    // -------------------------
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        // -------------------------
        // Números
        // -------------------------
        if (src == btn0) txtPantalla.setText(txtPantalla.getText() + "0");
        else if (src == btn1) txtPantalla.setText(txtPantalla.getText() + "1");
        else if (src == btn2) txtPantalla.setText(txtPantalla.getText() + "2");
        else if (src == btn3) txtPantalla.setText(txtPantalla.getText() + "3");
        else if (src == btn4) txtPantalla.setText(txtPantalla.getText() + "4");
        else if (src == btn5) txtPantalla.setText(txtPantalla.getText() + "5");
        else if (src == btn6) txtPantalla.setText(txtPantalla.getText() + "6");
        else if (src == btn7) txtPantalla.setText(txtPantalla.getText() + "7");
        else if (src == btn8) txtPantalla.setText(txtPantalla.getText() + "8");
        else if (src == btn9) txtPantalla.setText(txtPantalla.getText() + "9");

        // -------------------------
        // Punto decimal
        // -------------------------
        else if (src == btnPunto) {
            if (!txtPantalla.getText().contains(".")) {
                txtPantalla.setText(txtPantalla.getText() + ".");
            }
        }

        // -------------------------
        // Borrar pantalla
        // -------------------------
        else if (src == btnBorrar) {
            operador1 = operador2 = 0;
            operacion = -1;
            txtPantalla.setText("");
        }

        // -------------------------
        // Operaciones
        // -------------------------
        else if (src == btnMas) setOperacion(0);
        else if (src == btnMenos) setOperacion(1);
        else if (src == btnMul) setOperacion(2);
        else if (src == btnDiv) setOperacion(3);

        // -------------------------
        // Igual
        // -------------------------
        else if (src == btnIgual) calcular();
    }

    /**
     * Guarda el primer operando y la operación
     */
    private void setOperacion(int op) {
        if (!txtPantalla.getText().isEmpty() && !txtPantalla.getText().equals(".")) {
            operador1 = Double.parseDouble(txtPantalla.getText());
            operacion = op;
            txtPantalla.setText("");
        }
    }

    /**
     * Calcula el resultado de la operación y lo muestra en pantalla
     */
    private void calcular() {
        if (!txtPantalla.getText().isEmpty() && !txtPantalla.getText().equals(".")) {
            operador2 = Double.parseDouble(txtPantalla.getText());
            double resultado = 0;
            switch (operacion) {
                case 0: resultado = operador1 + operador2; break;
                case 1: resultado = operador1 - operador2; break;
                case 2: resultado = operador1 * operador2; break;
                case 3: 
                    if (operador2 != 0) resultado = operador1 / operador2;
                    else txtPantalla.setText("Error: Div/0");
                    return;
            }
            txtPantalla.setText("" + resultado);
            operador1 = resultado;
        }
    }
}
