package segundo_trimestre;

import java.awt.Button;
import java.awt.Checkbox;
import java.awt.CheckboxGroup;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

public class ejercicio5 implements WindowListener, ActionListener

{
	Frame ventana = new Frame("Vehículos");
	Panel panel1 = new Panel();
	Panel panel2 = new Panel();
	Panel panel3 = new Panel();
	Panel panel4 = new Panel();
	
	Label etiqueta = new Label ("¿Tipo de motorización?");
	CheckboxGroup grupoMotor = new CheckboxGroup();
	Checkbox uno = new Checkbox ("Gasolina", false, grupoMotor);
	Checkbox dos = new Checkbox ("Diésel", false, grupoMotor);
	Checkbox tres = new Checkbox ("Híbrido", false, grupoMotor);
	Checkbox cuatro = new Checkbox ("Eléctrico", false, grupoMotor);
	Label etiqueta2 = new Label ("¿Numero de puertas?");
	CheckboxGroup grupoPuertas = new CheckboxGroup();
	Checkbox cinco = new Checkbox ("3 puertas", false, grupoPuertas);
	Checkbox seis = new Checkbox ("4 puertas", false, grupoPuertas);
	Checkbox siete = new Checkbox ("5 puertas", false, grupoPuertas);
	Label etiqueta3 = new Label ("¿Pintura Metalizada?");
	CheckboxGroup grupoMetal = new CheckboxGroup();
	Checkbox ocho = new Checkbox ("Sí", false, grupoMetal);
	Checkbox nueve = new Checkbox ("No", false, grupoMetal);
	Button btnCalcular = new Button("Calcular presupuesto");
	TextField txtPresupuesto = new TextField(20);
	
	public ejercicio5()
	{
		ventana.setLayout(new FlowLayout());
		ventana.addWindowListener(this);//para que laventana se cierre
		btnCalcular.addActionListener(this);//añadir listener al boton para que funcione
		panel1.add(etiqueta);
		panel1.add(uno);
		panel1.add(dos);
		panel1.add(tres);
		panel1.add(cuatro);
		ventana.add(panel1);
		panel2.add(etiqueta2);
		panel2.add(cinco);
		panel2.add(seis);
		panel2.add(siete);
		ventana.add(panel2);
		panel3.add(etiqueta3);
		panel3.add(ocho);
		panel3.add(nueve);
		ventana.add(panel3);
		panel4.add(btnCalcular);
		txtPresupuesto.setEnabled(false);//para que no se pueda modificar el txt
		panel4.add(txtPresupuesto);
		ventana.add(panel4);
		ventana.setSize(450,250);
		ventana.setResizable(false);
		ventana.setLocationRelativeTo(null);
		ventana.setVisible(true);
	}
public static void main(String[] args)
{
		new ejercicio5();
}

	public void actionPerformed(ActionEvent e) {
		int resultado = 0;
		if(uno.getState()==true) //Gasolina
		{
			resultado = resultado + 7000;
		}
		else if(dos.getState()==true) // se pone else if para que no elijas dos opciones del mismo grupo de check boxes
		{
			resultado = resultado + 8000;
		}
		else if(tres.getState()==true) 
		{
			resultado = resultado + 9000;
		}
		else if(cuatro.getState()==true) 
		{
			resultado = resultado + 8500;
		}
		if(cinco.getState()==true) // se vuelve a poner if en el siguiente grupo de check boxes
		{
			resultado = resultado + 2000;
		}
		else if(seis.getState()==true) 
		{
			resultado = resultado + 3000;
		}
		else if(siete.getState()==true) 
		{
			resultado = resultado + 2500;
		}
		if(ocho.getState()==true) 
		{
			resultado = resultado + 1500;
		}
		txtPresupuesto.setText(resultado+" €");
	}
	public void windowOpened(WindowEvent e) {}
	public void windowClosing(WindowEvent e) {
		System.exit(0);
	}
	public void windowClosed(WindowEvent e) {}
	public void windowIconified(WindowEvent e) {}
	public void windowDeiconified(WindowEvent e) {}
	public void windowActivated(WindowEvent e) {}
	public void windowDeactivated(WindowEvent e) {}
	
}
