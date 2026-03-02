// Paquete donde se encuentra la clase
package segundo_trimestre;

// Importación de clases necesarias de AWT y eventos
import java.awt.Dialog;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.Menu;
import java.awt.MenuBar;
import java.awt.MenuItem;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

// La clase implementa dos interfaces:
// WindowListener -> para controlar eventos de la ventana
// ActionListener -> para controlar los clics en los menús
public class Ejercicio8 implements WindowListener, ActionListener {

    // Ventana principal
    Frame ventana = new Frame("Menú");

    // Barra de menú superior
    MenuBar barraMenu = new MenuBar();

    // Menús principales
    Menu articulos = new Menu("Artículos");
    Menu clientes = new Menu("Clientes");
    Menu facturas = new Menu("Facturas");

    // Opciones del menú Artículos
    MenuItem articuloNuevo = new MenuItem("Nuevo Artículo");
    MenuItem articuloEliminar = new MenuItem("Eliminar Artículo");
    MenuItem articuloConsultar = new MenuItem("Consultar Artículo");

    // Opciones del menú Clientes
    MenuItem clientesNuevo = new MenuItem("Nuevo Cliente");
    MenuItem clientesEliminar = new MenuItem("Eliminar Cliente");
    MenuItem clientesConsultar = new MenuItem("Consultar Cliente");

    // Opción principal del menú Facturas
    MenuItem facturasNueva = new MenuItem("Nueva Factura");

    // Submenú dentro de Facturas
    Menu mnuFacturasConsultar = new Menu("Consultar");
    MenuItem mniFacturasConsultarUna = new MenuItem("Una Factura");
    MenuItem mniFacturasConsultarTodas = new MenuItem("Todas las Facturas");

    // Diálogo modal (bloquea la ventana principal)
    Dialog dlgDialogo = new Dialog(ventana, "Diálogo con mensaje", true);

    // Etiqueta donde se mostrará el mensaje
    Label lblMensaje = new Label("");

    // Constructor: se ejecuta al crear el objeto
    public Ejercicio8() {

        // Layout de la ventana principal
        ventana.setLayout(new FlowLayout());

        // Se añade la barra de menú a la ventana
        ventana.setMenuBar(barraMenu);

        // Añadimos opciones al menú Artículos
        articulos.add(articuloNuevo);
        articulos.add(articuloEliminar);
        articulos.add(articuloConsultar);

        // Asociamos los listeners a las opciones
        articuloNuevo.addActionListener(this);
        articuloEliminar.addActionListener(this);
        articuloConsultar.addActionListener(this);

        // Añadimos opciones al menú Clientes
        clientes.add(clientesNuevo);
        clientes.add(clientesEliminar);
        clientes.add(clientesConsultar);

        clientesNuevo.addActionListener(this);
        clientesEliminar.addActionListener(this);
        clientesConsultar.addActionListener(this);

        // Menú Facturas
        facturas.add(facturasNueva);

        // Submenú Consultar dentro de Facturas
        mnuFacturasConsultar.add(mniFacturasConsultarUna);
        mnuFacturasConsultar.add(mniFacturasConsultarTodas);

        facturas.add(mnuFacturasConsultar);

        facturasNueva.addActionListener(this);
        mniFacturasConsultarUna.addActionListener(this);
        mniFacturasConsultarTodas.addActionListener(this);

        // Añadimos los menús a la barra
        barraMenu.add(articulos);
        barraMenu.add(clientes);
        barraMenu.add(facturas);

        // Listener para cerrar la ventana
        ventana.addWindowListener(this);

        // Configuración de la ventana
        ventana.setSize(350, 200);
        ventana.setResizable(false);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);

        // Configuración del diálogo
        dlgDialogo.setLayout(new FlowLayout());
        dlgDialogo.setSize(200, 150);
        dlgDialogo.setResizable(false);
        dlgDialogo.setLocationRelativeTo(null);
        dlgDialogo.addWindowListener(this);
    }

    // Método principal
    public static void main(String[] args) {
        new Ejercicio8();
    }

    // Evento al cerrar ventana o diálogo
    @Override
    public void windowClosing(WindowEvent we) {
        // Si está abierto el diálogo, se cierra solo el diálogo
        if (dlgDialogo.isVisible()) {
            dlgDialogo.setVisible(false);
        } 
        // Si no, se cierra el programa
        else {
            System.exit(0);
        }
    }

    // Métodos obligatorios del WindowListener (no usados)
    public void windowActivated(WindowEvent we) {}
    public void windowClosed(WindowEvent we) {}
    public void windowDeactivated(WindowEvent we) {}
    public void windowDeiconified(WindowEvent we) {}
    public void windowIconified(WindowEvent we) {}
    public void windowOpened(WindowEvent we) {}

    // Método que se ejecuta al pulsar cualquier opción del menú
    @Override
    public void actionPerformed(ActionEvent ae) {

        // Obtenemos el elemento que ha generado el evento
        Object a = ae.getSource();

        // Comprobamos qué opción se ha pulsado
        if (a.equals(articuloNuevo)) {
            lblMensaje.setText("Artículo Nuevo");
        } else if (a.equals(articuloEliminar)) {
            lblMensaje.setText("Artículo Eliminar");
        } else if (a.equals(articuloConsultar)) {
            lblMensaje.setText("Artículo Consultar");
        } else if (a.equals(clientesNuevo)) {
            lblMensaje.setText("Cliente Nuevo");
        } else if (a.equals(clientesEliminar)) {
            lblMensaje.setText("Cliente Eliminar");
        } else if (a.equals(clientesConsultar)) {
            lblMensaje.setText("Cliente Consultar");
        } else if (a.equals(facturasNueva)) {
            lblMensaje.setText("Factura Nueva");
        } else if (a.equals(mniFacturasConsultarUna)) {
            lblMensaje.setText("Consultar UNA factura");
        } else {
            lblMensaje.setText("Consultar TODAS las facturas");
        }

        // Limpiamos el diálogo por si ya tenía algo
        dlgDialogo.removeAll();

        // Añadimos la etiqueta con el mensaje
        dlgDialogo.add(lblMensaje);

        // Mostramos el diálogo
        dlgDialogo.setVisible(true);
    }
}
