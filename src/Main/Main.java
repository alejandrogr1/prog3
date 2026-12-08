package Main;

import javax.swing.JFrame;

import bd.BD;
import gui.VentanaLogin;

public class Main extends JFrame {

	private static final long serialVersionUID = 1L;

	public static void main(String[] args) {
		//En la ventana login al dar a iniciar sesión abre la interfaz Home
		BD bd = new BD();
		bd.initBD("DATABASE.DB");
		new VentanaLogin(bd);
	}

}
