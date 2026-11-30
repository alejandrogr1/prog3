package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import domain.Usuario;

public class InterfazPerfil extends JFrame{
	
	public InterfazPerfil() {
	//Ventana
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(1800, 1000);
		setResizable(false);
		setLocationRelativeTo(null);
		this.setJMenuBar(new InterfazHerramientas().añadirMenu(this));
		setLayout(new BorderLayout());
		//Usuario de ejemplo hasta implementar BD
		Usuario usuario = new Usuario("ejemplo", "1234", "Ejemplo", "prueba@gmail.com");
		usuario.setVip(true);
		
		JPanel panelPerfil = new JPanel(new GridLayout(3,1, 0, 30));
		
		ImageIcon icono = new ImageIcon(getClass().getResource("/images/Perfil.png"));
		icono = new InterfazHerramientas().imageResize(icono, 150, 150);
		
		JLabel imagenPerfil = new JLabel(icono);
		
		// Si es vip texto en rosa e imagen de corona
		String tipoCuenta = " ";
		if (usuario.isVip()) {
			tipoCuenta = "VIP";
		}else {
			tipoCuenta = "Normal";
		}
		JLabel labelVip = new JLabel("Plan de pago: " + tipoCuenta, JLabel.CENTER);
		labelVip.setFont(new Font("Verdana", Font.PLAIN, 30));
		if (usuario.isVip()) {
			labelVip.setForeground(new Color(178, 16, 128));
			ImageIcon iconovip = new ImageIcon(getClass().getResource("/images/vip.png"));
			iconovip = new InterfazHerramientas().imageResize(iconovip, 30, 30);
			labelVip.setIcon(iconovip);
			labelVip.setHorizontalTextPosition(JLabel.LEFT);
			labelVip.setFont(new Font("Verdana", Font.BOLD, 25));
		}
		//Cabecera, foto de perfil y plan de pago
		JPanel panelCabecera = new JPanel(new GridLayout(2, 1));
		panelCabecera.add(imagenPerfil);
		panelCabecera.add(labelVip);
		//llamada a funcion para crear los datos del perfil segun la informacion
		JPanel panelDatos = new JPanel(new GridLayout(1, 2, 20, 0));
		panelDatos.add(crearApartado("Favoritos", "12", new Color(33, 29, 104), new Color(132, 128, 192)));
		panelDatos.add(crearApartado("Pendientes", "20", new Color(83, 79, 159), new Color(114, 106, 255)));
		
		JPanel panelCuenta = new JPanel(new GridLayout(1, 3, 20, 0));
		panelCuenta.add(crearApartado("Usuario", usuario.getNombreUsuario(), new Color(117, 37, 116), new Color(214, 159, 213)));
		panelCuenta.add(crearApartado("Nombre", usuario.getNombre(), new Color(117, 37, 116), new Color(214, 159, 213)));
		panelCuenta.add(crearApartado("Email", usuario.getEmail(), new Color(117, 37, 116), new Color(214, 159, 213)));
		
		panelPerfil.add(panelCabecera);
		panelPerfil.add(panelCuenta);
		panelPerfil.add(panelDatos);
		
		
		add(panelPerfil, BorderLayout.CENTER);
	}
	//Crea tarjeta con bordes de colores, y de background, con titulo e informacion correspondiente
	private JPanel crearApartado(String titulo, String valor, Color color, Color fondo) {
		JPanel apartado = new JPanel(new BorderLayout());
		apartado.setBorder(BorderFactory.createLineBorder(color));
		JLabel info = new JLabel(valor, JLabel.CENTER);
		info.setFont(new Font("Verdana", Font.BOLD, 40));
		info.setForeground(color);
		JLabel areaInfo = new JLabel(titulo, JLabel.CENTER);
		areaInfo.setFont(new Font("Verdana", Font.PLAIN, 30));
		apartado.add(areaInfo, BorderLayout.NORTH);
		apartado.add(info, BorderLayout.CENTER);
		apartado.setBackground(fondo);
		return apartado;
	}

}
