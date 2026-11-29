package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import domain.Usuario;

public class InterfazPerfil extends JFrame{
	
	public InterfazPerfil() {
	
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(1800, 1000);
		setResizable(false);
		setLocationRelativeTo(null);
		this.setJMenuBar(new InterfazHerramientas().añadirMenu(this));
		setLayout(new BorderLayout());
		
		Usuario usuario = new Usuario("ejemplo", "1234", "Ejemplo", "prueba@gmail.com");
		usuario.setVip(true);
		
		JPanel panelPerfil = new JPanel(new GridLayout(5,1));
		
		ImageIcon icono = new ImageIcon(getClass().getResource("/images/Perfil.png"));
		icono = new InterfazHerramientas().imageResize(icono, 150, 150);
		
		JLabel imagenPerfil = new JLabel(icono);
		panelPerfil.add(imagenPerfil);
		
		
		JLabel labelNomUsuario = new JLabel("Usuario: " + usuario.getNombreUsuario(), JLabel.CENTER);
		labelNomUsuario.setFont(new Font("Verdana", Font.PLAIN, 25));
		JLabel labelNombre = new JLabel("Nombre: " + usuario.getNombre(), JLabel.CENTER);
		labelNombre.setFont(new Font("Verdana", Font.PLAIN, 25));
		JLabel labelEmail = new JLabel("Email: " + usuario.getEmail(), JLabel.CENTER);
		labelEmail.setFont(new Font("Verdana", Font.PLAIN, 25));
		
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
		
		panelPerfil.add(labelNomUsuario);
		panelPerfil.add(labelNombre);
		panelPerfil.add(labelEmail);
		panelPerfil.add(labelVip);
		
		
		add(panelPerfil, BorderLayout.CENTER);
	}
	

}
