package segundo_trimestre;

// Importaciones necesarias para la interfaz gráfica AWT
import java.awt.Choice;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.TextField;

// Importaciones para manejar eventos
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

public class Ejercicio6 implements WindowListener, ItemListener {

    // Ventana principal
    Frame ventana = new Frame("Provincias");

    // Array con los nombres de las provincias
    String[] provincias = {
        "Seleccione una provincia", "Alava", "Albacete", "Alicante", "Almería",
        "Asturias", "Avila", "Badajoz", "Barcelona", "Burgos", "Cáceres",
        "Cádiz", "Cantabria", "Castellón", "Ciudad Real", "Córdoba",
        "La Coruña", "Cuenca", "Gerona", "Granada", "Guadalajara",
        "Guipúzcoa", "Huelva", "Huesca", "Islas Baleares", "Jaén",
        "León", "Lérida", "Lugo", "Madrid", "Málaga", "Murcia",
        "Navarra", "Orense", "Palencia", "Las Palmas", "Pontevedra",
        "La Rioja", "Salamanca", "Segovia", "Sevilla", "Soria",
        "Tarragona", "Santa Cruz de Tenerife", "Teruel", "Toledo",
        "Valencia", "Valladolid", "Vizcaya", "Zamora", "Zaragoza"
    };

    // Desplegable (Choice) para seleccionar provincias
    Choice choProvincias = new Choice();

    // Array con los gentilicios (mismo orden que provincias)
    String[] gentilicios = {
        "No ha elegido ninguna opción",
        "Alavés/Alavesa o Babazorro/rra",
        "Albaceteño/ña o Albacetense",
        "Alicantino/na",
        "Almeriense, Urcitano/na",
        "Asturiano/na, Astur",
        "Abulense, Avilés/esa",
        "Pacense, Badajocense, Badajoceño/ña",
        "Barcelonés/esa, Barcinonense",
        "Burgalés/esa",
        "Cacereño/ña",
        "Gaditano/na",
        "Cántabro/a",
        "Castellonense",
        "Ciudadrealeño/ña",
        "Cordobés/esa",
        "Coruñés",
        "Conquense",
        "Gerundense, Gironés/esa",
        "Granadino/na",
        "Guadalajarño/ña, Caracense, Arriacense",
        "Guipuzcoano/na",
        "Onubense",
        "Oscense",
        "Balear",
        "Jaenés/esa, Jaenero/ro, Jienense, Giennense",
        "Leonés/esa",
        "Leridano",
        "Lucense",
        "Madrileño/ña",
        "Malagueño/ña",
        "Murciano/na",
        "Navarro/rra",
        "Orensano/na",
        "Palentino/na",
        "Palmense",
        "Pontevedrés/esa",
        "Riojano/a",
        "Salamanquino/na",
        "Segoviano/na",
        "Sevillano/na, Hispalense",
        "Soriano/na",
        "Tarracconense/a",
        "Santacrucero/ra",
        "Turolense",
        "Toledano/na",
        "Valenciano/na",
        "Pucelano/na",
        "Vizcaíno/na",
        "Zamorano/na",
        "Zaragozano/na"
    };

    // Campo de texto donde se mostrará el gentilicio
    TextField txtGentilicio = new TextField(30);

    // Constructor: configura la ventana y los componentes
    public Ejercicio6() {

        // Layout de la ventana
        ventana.setLayout(new FlowLayout());

        // Añadir listeners
        ventana.addWindowListener(this);
        choProvincias.addItemListener(this);

        // Rellenar el Choice con las provincias
        for (String provincia : provincias) {
            choProvincias.add(provincia);
        }

        // El TextField solo muestra información, no se edita
        txtGentilicio.setEditable(false);

        // Añadir componentes a la ventana
        ventana.add(choProvincias);
        ventana.add(txtGentilicio);

        // Configuración de la ventana
        ventana.setSize(300, 150);
        ventana.setResizable(false);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }

    // Método principal
    public static void main(String[] args) {
        new Ejercicio6();
    }

    // Evento cuando se selecciona una provincia
    @Override
    public void itemStateChanged(ItemEvent e) {
        int index = choProvincias.getSelectedIndex();

        // Mostrar el gentilicio correspondiente
        if (index >= 0 && index < gentilicios.length) {
            txtGentilicio.setText(gentilicios[index]);
        }
    }

    // Métodos del WindowListener (obligatorios)
    public void windowOpened(WindowEvent we) {}
    public void windowActivated(WindowEvent we) {}
    public void windowDeactivated(WindowEvent we) {}
    public void windowIconified(WindowEvent we) {}
    public void windowDeiconified(WindowEvent we) {}
    public void windowClosed(WindowEvent we) {}

    // Cerrar la aplicación al cerrar la ventana
    public void windowClosing(WindowEvent we) {
        System.exit(0);
    }
}
