package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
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

public class VentanaLogin extends JFrame {

	/**
	 * Esta ventana se hace cargo del Inicio de sesion
	 */
	private static final long serialVersionUID = 1L;
	
	private JPanel pCentro,pNorte,pSur,pUsuario,pContrasenya,pCampoNombre,pCampoContraseña;
	private JLabel lNombre,lContraseña,lVentana;
	private JTextField tNombre,tContraseña;
	private JButton iniciarSesion,crearCuenta;
	
	private BD bd;
	
	public VentanaLogin(BD bd) {
		
		
		//PROPIEDADES
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setBounds(600, 400, 300, 300);
		setTitle("Inicio Sesion");
		setResizable(false);
		
		//PANELES
		pCentro = new JPanel(new GridLayout(2,1,20,20));
		pUsuario = new JPanel(new GridLayout(2,1,10,10));
		pContrasenya = new JPanel(new GridLayout(2,1,10,10));
		add(pCentro,BorderLayout.CENTER);

		pNorte = new JPanel();
		add(pNorte,BorderLayout.NORTH);

		pSur = new JPanel();
		add(pSur,BorderLayout.SOUTH);

		iniciarSesion = new JButton("Iniciar Sesión");
		iniciarSesion.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				String Usuario = tNombre.getText().trim();
				String contrasenya = tContraseña.getText();
				
				if(Usuario.isEmpty() || contrasenya.isEmpty()) {
					JOptionPane.showMessageDialog(VentanaLogin.this,
			                "Rellena usuario y contraseña",
			                "Campos vacíos",
			                JOptionPane.WARNING_MESSAGE);
			            return;
				}
				
				if(bd.login(Usuario, contrasenya)) {
					new InterfazHome(bd).setVisible(true);
			        dispose();
				// cierra la ventanalogin y abre home
				}else {
					JOptionPane.showMessageDialog(VentanaLogin.this,
			                "Usuario o contraseña incorrectos",
			                "Error de login",
			                JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
		getRootPane().setDefaultButton(iniciarSesion);
		
		crearCuenta = new JButton("Crear Cuenta");
		crearCuenta.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				new InterfazCuenta(bd).setVisible(true);
				dispose();
				
			}
		});
		
		pSur.add(iniciarSesion);
		pSur.add(crearCuenta);

		lVentana = new JLabel("INICIO DE SESION");

		lNombre = new JLabel("Usuario");
		lNombre.setHorizontalAlignment(JLabel.CENTER);
		tNombre = new JTextField(15);
		
		lContraseña = new JLabel("Contraseña");
		lContraseña.setHorizontalAlignment(JLabel.CENTER);
		tContraseña = new JTextField(15);

		pCampoNombre = new JPanel(new FlowLayout(FlowLayout.CENTER));
		pCampoNombre.add(tNombre);

		pCampoContraseña = new JPanel(new FlowLayout(FlowLayout.CENTER));
		pCampoContraseña.add(tContraseña);

		pNorte.add(lVentana);
		
		pUsuario.add(lNombre);
		pUsuario.add(pCampoNombre);
		
		pContrasenya.add(lContraseña);
		pContrasenya.add(pCampoContraseña);
		
		pCentro.add(pUsuario);
		pCentro.add(pContrasenya);

		
		setVisible(true);
	}
	
	
}
