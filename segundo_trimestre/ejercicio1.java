package segundo_trimestre;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.TextField;
import java.awt.Button;
import java.awt.Label;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

public class ejercicio1 implements ActionListener, WindowListener
{
		
Frame ventana = new Frame("Ejercicio 1");
TextField txtNumero = new TextField(5);//El cuadro de texto
Button btnCalcular = new Button("Calcular");
Label lblResultado = new Label ("              ");
public ejercicio1()
{
	btnCalcular.addActionListener(this);
	ventana.addWindowListener(this);
	ventana.setLayout(new FlowLayout());//Establecer la dsitribución de los componentes
	ventana.setSize(400,70);//Tamaño (ancho x alto)
	ventana.add(txtNumero);
	ventana.add(btnCalcular);
	ventana.add(lblResultado);
	ventana.setBackground(Color.blue);//fondo azul
	ventana.setResizable(false);//No permitir redimensionar la ventana
	ventana.setLocationRelativeTo(null);//Centrar la ventana
	ventana.setVisible(true);//Hacer visible la ventana
}
	public static void main(String[] args) 
	{
	new ejercicio1();

	}
	@Override
	public void actionPerformed(ActionEvent e)
	{
		int numero = Integer.parseInt(txtNumero.getText());
		if(numero % 2 == 0)
		{
			// es par
			lblResultado.setText("Es PAR");
		}
		else
		{
			//es impar
			lblResultado.setText("Es IMPAR");
		}	
	}
	@Override
	public void windowOpened(WindowEvent e) {
	}
	@Override
	public void windowClosing(WindowEvent e) {
	System.exit(0);	
	}
	@Override
	public void windowClosed(WindowEvent e) {
	}
	@Override
	public void windowIconified(WindowEvent e) {
	}
	@Override
	public void windowDeiconified(WindowEvent e) {	
	}
	@Override
	public void windowActivated(WindowEvent e) {}
	@Override
	public void windowDeactivated(WindowEvent e) {}							
}

