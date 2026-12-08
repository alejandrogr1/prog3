package bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import domain.Catalogo;
import domain.Contenido;
import domain.Genero;
import domain.Pelicula;
import domain.Serie;
import domain.Usuario;

/*
 * 
Para poder conectarnos y ejecutar sentencias SQL sobre la BBDD necesitamos un objeto Connection
3 formas:
	- Declarado como atributo no static
	- Declarado como atributo static
	- No declarado como atributo -> Declarado de forma local en cada método
	                              Connection con = DriverManager.getConnection("jdbc:sqlite:" + nombreBD);
 * 
 * */
public class BD {

	private Connection con; // Nos sirve para conectarnos con la base de datos

	/**
	 * Método que realiza la conexión con la base de datos
	 * 
	 * @param nombreBD : Nombre de la base de datos a la que nos vamos a conectar
	 * @return
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 */
	public void initBD(String nombreBD) {
		con = null;

		try {
			Class.forName("org.sqlite.JDBC");
			con = DriverManager.getConnection("jdbc:sqlite:" + nombreBD);

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Metodo que cierra la conexion con con la base de datos
	 */
	public void closeBD() {
		if (con != null) {
			try {
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}else {
			System.err.println("No hay conexión con la BD");
		}
	}
	
	/**
	 * Metodo que crea una tabla para Peliculas
	 */
	public void crearTablaPeliculas() {
		String sql = "CREATE TABLE IF NOT EXISTS Peliculas ("
				   + "nombre TEXT PRIMARY KEY NOT NULL,"
				   + "genero TEXT,"
				   + "anyo int,"
				   + "descripcion TEXT,"
				   + "rating double,"
				   + "VIP int,"
				   + "duracion int);";
		try {
			PreparedStatement ps = con.prepareStatement(sql);
			ps.execute();
			ps.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	/**
	 * Metodo que crea una tabla para Series
	 */
	public void crearTablaSeries() {
		String sql = "CREATE TABLE IF NOT EXISTS Series ("
				+ "nombre TEXT PRIMARY KEY NOT NULL,"
				+ "genero TEXT,"
				+ "anyo int,"
				+ "descripcion TEXT,"
				+ "rating double,"
				+ "VIP int,"
				+ "temporadas int,"
				+ "episodios int);";
		
		try {
			PreparedStatement ps = con.prepareStatement(sql);
			ps.execute();
			ps.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Metodo que crea una tabla para Usuarios
	 */
	public void crearTablaUsuarios() {
		String sql = "CREATE TABLE IF NOT EXISTS Usuarios ("
				+ "Usuario TEXT PRIMARY KEY NOT NULL,"
				+ "contrasenya TEXT,"
				+ "nombre TEXT,"
				+ "email TEXT);";
		
		try {
			PreparedStatement ps = con.prepareStatement(sql);
			ps.execute();
			ps.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	/**
	 * Metodo que vacía las tablas antes de volver a insertar los datos de ejemplo.
	 * Así MainBD se puede ejecutar varias veces sin que falle por claves primarias repetidas.
	 */
	public void vaciarTablas() {
		String[] tablas = {"Peliculas", "Series", "Usuarios"};

		for (String tabla : tablas) {
			// El nombre de una tabla no se puede pasar con '?', pero aquí viene de un array fijo (no lo escribe el usuario)
			String sql = "DELETE FROM " + tabla + ";";

			// try-with-resources: el PreparedStatement se cierra solo, aunque haya error
			try (PreparedStatement ps = con.prepareStatement(sql)) {
				int filas = ps.executeUpdate(); // devuelve el número de filas borradas
				System.out.println("Tabla " + tabla + " vaciada (" + filas + " filas borradas)");
			} catch (SQLException e) {
				System.err.println("Error al vaciar la tabla " + tabla);
				e.printStackTrace();
			}
		}
	}

	/**
	 * Metodo que inserta Peliculas en la tabla Peliculas
	 * 
	 * @param p
	 */
	public void insertarCatalogoPeliculas(ArrayList<Contenido>l) {
		
		for (Contenido c : l) {
			
			if(c instanceof Pelicula) {
			
				Pelicula p = (Pelicula) c;
		
				String sql = "INSERT INTO Peliculas(nombre,genero,anyo,descripcion,rating,VIP,duracion)"
						+ " VALUES (?,?,?,?,?,?,?);";
				
				try {
					PreparedStatement ps = con.prepareStatement(sql);
					ps.setString(1, p.getTitulo());
					ps.setString(2, p.getGenero().toString());
					ps.setInt(3, p.getAnyo());
					ps.setString(4, p.getSinopsis());
					ps.setDouble(5, p.getValoracion());
					ps.setInt(6, p.isSoloVip() ? 1:0);
					ps.setInt(7, p.getDuracionMinutos());
					
					ps.execute();
					ps.close();
					
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}
	
	/**
	 * Metodo que inserta Series en la tabla Series
	 * @param l
	 */
	public void insertarCatalogoSeries(ArrayList<Contenido>l) {
			
			for (Contenido c : l) {
				
				if(c instanceof Serie) {
				
					Serie s = (Serie) c;
			
					String sql = "INSERT INTO Series(nombre,genero,anyo,descripcion,rating,VIP,temporadas,episodios)"
							+ " VALUES (?,?,?,?,?,?,?,?);";
					
					try {
						PreparedStatement ps = con.prepareStatement(sql);
						ps.setString(1, s.getTitulo());
						ps.setString(2, s.getGenero().toString());
						ps.setInt(3, s.getAnyo());
						ps.setString(4, s.getSinopsis());
						ps.setDouble(5, s.getValoracion());
						ps.setInt(6, s.isSoloVip() ? 1:0);
						ps.setInt(7, s.getTemporadas());
						ps.setInt(8, s.getEpisodios());
						
						ps.execute();
						ps.close();
						
					} catch (SQLException e) {
						e.printStackTrace();
					}
				}
			}
		}
	
	
	/**
	 * Metodo que inserta Usuarios en la tabla Usuarios
	 * 
	 * @param u
	 */
	public void insertarUsuarios(Usuario u) {
		
		String sql = "INSERT INTO Usuarios(Usuario,contrasenya,nombre,email) VALUES(?,?,?,?)";
		
		try {
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, u.getNombreUsuario());
			ps.setString(2, u.getContrasenyaEXCLUSIVOBD());
			ps.setString(3, u.getNombre());
			ps.setString(4, u.getEmail());
			
			ps.execute();
			ps.close();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	
	/**
	 * TODO: Metodo para uso de VentanaLogin
	 * @param nombreUsuario
	 */
	public boolean login(String nombreUsuario,String contrasenya) {
		
		String sql = "SELECT contrasenya FROM Usuarios WHERE Usuario = ?;" ;
		
		try (PreparedStatement ps = con.prepareStatement(sql)){
			
			ps.setString(1, nombreUsuario);
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				String contrasenyaBD = rs.getString("contrasenya");
				return contrasenyaBD.equals(contrasenya);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return false;
		
	}
	
	
	/**
	 * Metodo que devuelve los datos del Catalogo
	 * 
	 * @return Catalogo
	 */
	public Catalogo ReturnCatalogoBD() {
	    Catalogo cat = new Catalogo();
	    
	    // Películas
	    String sql = "SELECT * FROM Peliculas";
	    try (PreparedStatement ps = con.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {
	        while (rs.next()) {
	            Genero gen = Genero.desdeTexto(rs.getString("genero"));
	            if (gen == null) continue;
	            
	            Pelicula p = new Pelicula(
	                rs.getString("nombre"),
	                gen,
	                rs.getInt("anyo"),
	                rs.getString("descripcion"),
	                rs.getDouble("rating"),
	                rs.getInt("VIP") == 1,
	                rs.getInt("duracion")
	            );
	            cat.añadirContenido(p);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    
	    // Series
	    sql = "SELECT * FROM Series";
	    try (PreparedStatement ps = con.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {
	        while (rs.next()) {
	            Genero gen = Genero.desdeTexto(rs.getString("genero"));
	            if (gen == null) continue;
	            
	            Serie s = new Serie(
	                rs.getString("nombre"),
	                gen,
	                rs.getInt("anyo"),
	                rs.getString("descripcion"),
	                rs.getDouble("rating"),
	                rs.getInt("VIP") == 1,
	                rs.getInt("temporadas"),
	                rs.getInt("episodios")
	            );
	            cat.añadirContenido(s);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    
	    return cat;
	}
	
	
	/**
	 * Recibe un Usuario y comprueba si existe en la BD
	 * 
	 * 
	 * @param u
	 * @return false si no existe, true si existe
	 */
	public boolean checkUser(String u) {
		
		String sql = "SELECT Usuario FROM Usuarios WHERE Usuario = ?;";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, u);
			
			try (ResultSet rs = ps.executeQuery()) {
	            return rs.next();   //True si existe, False is no existe
	        }
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
	
}
