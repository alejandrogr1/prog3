package gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import bd.BD;
import domain.Usuario;

public class InterfazCuenta extends JFrame{

	private static final long serialVersionUID = 1L;
	
	private JLabel lblUsuario, lblContrasenya, lblNombre, lblGmail;
	
	private JTextField tUsuario, tContrasenya, tNombre, tGmail;
	
	private JPanel Panel, pCentro, pSur;
	
	private JButton btnCrear, btnVolver;
	
	public InterfazCuenta(BD bd) {
		
		// TODO Interfaz para crear cuenta
		// Usuario u1 = new Usuario("JuanEpic32", "1234", "Juan", "Juan@gmail.com");
		
		//PROPIEDADES
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setBounds(600, 400, 300, 200);
		setTitle("Crear Cuenta");
		setResizable(false);
		
		
		//PANELES
		Panel = new JPanel(new BorderLayout(5,5));
		pCentro = new JPanel(new GridLayout(4,4,10,10));
		pSur = new JPanel();
		lblUsuario = new JLabel("Usuario: ");
		tUsuario = new JTextField(5);
		lblContrasenya = new JLabel("Contraseña: ");
		tContrasenya = new JTextField(5);
		lblNombre = new JLabel("Nombre: ");
		tNombre = new JTextField(5);
		lblGmail = new JLabel("Gmail: ");
		tGmail = new JTextField(5);
		
		btnCrear = new JButton("Crear Cuenta");
		btnCrear.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				String Usuario = tUsuario.getText().trim();
				String Contrasenya = tContrasenya.getText();
				String Nombre = tNombre.getText().trim();
				String Gmail = tGmail.getText().trim();
				
				boolean b =	bd.checkUser(Usuario);
				
				if(!Usuario.isEmpty() && b==false && Contrasenya.length()>=3 && !Nombre.isEmpty() && !Gmail.isEmpty()
						&& Gmail.contains("@") && Gmail.contains(".")) {
					Usuario u = new Usuario(Usuario, Contrasenya, Nombre, Gmail);
					bd.insertarUsuarios(u);
					
					JOptionPane.showMessageDialog(InterfazCuenta.this,
			                "EL Usuario se ha creado correctamente",
			                "Creacion de Usuario",
			                JOptionPane.INFORMATION_MESSAGE);
					
					new VentanaLogin(bd).setVisible(true);
					dispose();
					
				}else {
					JOptionPane.showMessageDialog(InterfazCuenta.this,
			                "Usuario ya existe o \nContraseña no valida o \nCampo vacio",
			                "Error de creacion",
			                JOptionPane.ERROR_MESSAGE);
				}
				
				
			}
		});
		
		getRootPane().setDefaultButton(btnCrear);
		
		
		btnVolver = new JButton("Volver");
		btnVolver.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				new VentanaLogin(bd).setVisible(true);
				dispose();
			}
		});
		
		
		add(Panel,BorderLayout.CENTER);
		Panel.add(pCentro);
		
		add(pSur,BorderLayout.SOUTH);
		
		
		//COMPONENTES
		pCentro.add(lblUsuario);
		lblUsuario.setHorizontalAlignment(JLabel.CENTER);
		pCentro.add(tUsuario);
		pCentro.add(lblContrasenya);
		lblContrasenya.setHorizontalAlignment(JLabel.CENTER);
		pCentro.add(tContrasenya);
		pCentro.add(lblNombre);
		lblNombre.setHorizontalAlignment(JLabel.CENTER);
		pCentro.add(tNombre);
		pCentro.add(lblGmail);
		lblGmail.setHorizontalAlignment(JLabel.CENTER);
		pCentro.add(tGmail);
		
		pSur.add(btnCrear);
		pSur.add(btnVolver);
		
		setVisible(true);
		
	}

}
