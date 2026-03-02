package segundo_trimestre;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.TextField;
import java.awt.Button;
import java.awt.Label;

public class Ejercicio2 {
	Frame ventana = new Frame("Ejercicio 2");
	TextField txtNumero = new TextField(5);//El cuadro de texto
	TextField txtNumero2 = new TextField(5);//El cuadro de texto
	TextField txtNumero3 = new TextField(10);//El cuadro de texto
	Button btnCalcular = new Button("Calcular");
	Label lblcantidad = new Label ("Introduzca la cantidad");
	Label lblporcentaje = new Label ("Introduzca el porcentaje");
	Label lblresultado = new Label ("Resultado");
public Ejercicio2()
{
	ventana.setLayout(new FlowLayout());//Establecer la dsitribución de los componentes
	ventana.setSize(700,70);//Tamaño (ancho x alto)

	ventana.add(lblcantidad);
	ventana.add(txtNumero);
	ventana.add(lblporcentaje);
	ventana.add(txtNumero2);
	ventana.add(btnCalcular);
	ventana.add(lblresultado);
	ventana.add(txtNumero3);
	ventana.setBackground(Color.blue);//fondo azul
	ventana.setResizable(false);//No permitir redimensionar la ventana
	ventana.setLocationRelativeTo(null);//Centrar la ventana
	txtNumero3.setEnabled(false);//para que aparezca en gris el ultimo txt y no se pueda escribir ene el
	ventana.setVisible(true);//Hacer visible la ventana
}
	public static void main(String[] args) 
	{
	new Ejercicio2();

	}

}

