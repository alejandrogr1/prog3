package bd;

import domain.Catalogo;
import domain.Usuario;

public class MainBD {
	public static void main(String[] args) {
		BD bd = new BD();
		Catalogo c = Catalogo.crearCatalogoDeEjemplo();
		
		bd.initBD("DATABASE.DB");
		bd.crearTablaPeliculas();
		bd.crearTablaSeries();
		bd.crearTablaUsuarios();

		// Borramos los datos anteriores para que no se repitan las claves primarias
//		bd.vaciarTablas();

		bd.insertarCatalogoPeliculas(c.getPeliculas());
		bd.insertarCatalogoSeries(c.getSeries());
		
		
		Usuario u1 = new Usuario("admin", "admin", "EQUIPO21", "test@gmail.com");
		bd.insertarUsuarios(u1);
		
		
		
		
		
		bd.closeBD();
	}

}
