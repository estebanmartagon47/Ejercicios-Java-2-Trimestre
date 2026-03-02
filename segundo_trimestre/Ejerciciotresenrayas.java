package segundo_trimestre;

// Imports necesarios para AWT y eventos
import java.awt.Button;
import java.awt.Dialog;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

// Clase principal
public class Ejerciciotresenrayas implements WindowListener, ActionListener {

    // Ventana principal
    Frame ventana = new Frame("3 en Raya");

    // Diálogo para mostrar mensajes (ganador o empate)
    Dialog dlgMensaje = new Dialog(ventana, "Resultado", true);
    Label lblMensaje = new Label("", Label.CENTER);

    // Botones del tablero
    Button[] botones = new Button[9];

    // Variables de control del juego
    int turno = 0;          // 0 = X, 1 = O
    int contador = 0;       // Número de jugadas
    boolean fin = false;    // Indica si la partida ha terminado

    // Constructor
    public Ejerciciotresenrayas() {

        // Layout del tablero
        ventana.setLayout(new GridLayout(3, 3));

        // Creamos y añadimos los 9 botones
        for (int i = 0; i < 9; i++) {
            botones[i] = new Button("");
            botones[i].addActionListener(this);
            ventana.add(botones[i]);
        }

        // Listener para la ventana
        ventana.addWindowListener(this);

        // Propiedades de la ventana
        ventana.setSize(350, 320);
        ventana.setLocationRelativeTo(null);
        ventana.setResizable(false);
        ventana.setVisible(true);

        // Configuración del diálogo
        dlgMensaje.setLayout(new GridLayout(2, 1));
        dlgMensaje.add(lblMensaje);

        Button btnReiniciar = new Button("Reiniciar");
        btnReiniciar.addActionListener(e -> {
            dlgMensaje.setVisible(false);
            reset();
        });

        dlgMensaje.add(btnReiniciar);
        dlgMensaje.setSize(200, 120);
        dlgMensaje.setLocationRelativeTo(null);
    }

    // Main
    public static void main(String[] args) {
        new Ejerciciotresenrayas();
    }

    // ===== EVENTOS DE BOTONES =====
    @Override
    public void actionPerformed(ActionEvent e) {

        // Si el juego ha terminado, no hacer nada
        if (fin) return;

        // Botón pulsado
        Button b = (Button) e.getSource();

        // Solo se puede jugar si está vacío
        if (!b.getLabel().equals("")) return;

        // Colocamos X o O según el turno
        if (turno == 0) {
            b.setLabel("X");
            turno = 1;
        } else {
            b.setLabel("O");
            turno = 0;
        }

        contador++;

        // Comprobamos si hay ganador
        if (hayGanador()) {
            fin = true;
            lblMensaje.setText("¡Tenemos ganador!");
            dlgMensaje.setVisible(true);
        }
        // Comprobamos empate
        else if (contador == 9) {
            fin = true;
            lblMensaje.setText("¡Empate!");
            dlgMensaje.setVisible(true);
        }
    }

    // ===== COMPROBAR GANADOR =====
    private boolean hayGanador() {

        int[][] combinaciones = {
            {0,1,2},{3,4,5},{6,7,8}, // Filas
            {0,3,6},{1,4,7},{2,5,8}, // Columnas
            {0,4,8},{2,4,6}          // Diagonales
        };

        for (int[] c : combinaciones) {
            String a = botones[c[0]].getLabel();
            String b = botones[c[1]].getLabel();
            String d = botones[c[2]].getLabel();

            if (!a.equals("") && a.equals(b) && b.equals(d)) {
                return true;
            }
        }
        return false;
    }

    // ===== REINICIAR PARTIDA =====
    private void reset() {
        for (Button b : botones) {
            b.setLabel("");
        }
        turno = 0;
        contador = 0;
        fin = false;
    }

    // ===== EVENTOS DE VENTANA =====
    public void windowClosing(WindowEvent e) {
        System.exit(0);
    }
    public void windowOpened(WindowEvent e) {}
    public void windowClosed(WindowEvent e) {}
    public void windowIconified(WindowEvent e) {}
    public void windowDeiconified(WindowEvent e) {}
    public void windowActivated(WindowEvent e) {}
    public void windowDeactivated(WindowEvent e) {}
}
