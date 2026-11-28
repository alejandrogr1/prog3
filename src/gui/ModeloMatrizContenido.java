package gui;

import java.util.Arrays;
import java.util.List;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import domain.Contenido;
import domain.Genero;

public class ModeloMatrizContenido extends DefaultTableModel{

	/**
	 * TODO
	 * Este archivo se hace cargo del modelo de la JTable de Up&Coming 
	 * 
	 */
	
	private static final long serialVersionUID = 1L;
	// Columnas ordenadas de mayor a menor nota: se leen como 4,5 o más, 4 o más...
	 private List<String> lTitulos = Arrays.asList("", "4,5+ estrellas", "4+ estrellas", "3,5+ estrellas", "2,5+ estrellas");
	    private Object[][] matriz;

	    public ModeloMatrizContenido(List<Contenido> listaContenidos) {
	        // 1 fila por cada género, 1 + 4 columnas (género + rangos)
	        matriz = new Object[Genero.values().length][lTitulos.size()];

	        // Columna 0: nombre del género
	        for (int f = 0; f < matriz.length; f++) {
	            matriz[f][0] = Genero.values()[f];
	        }

	        // Rellenar celdas según género y rango de valoración
	        for (Contenido c : listaContenidos) {
	            int fila = c.getGenero().ordinal(); // A->0, B->1...
	            int columna = obtenerColumnaValoracion(c.getValoracion());
	            if (columna != -1) {
	                // Si ya hay uno en esa celda, puedes concatenar o guardar en lista.
	                // Aquí guardamos el primero que aparezca:
	                if (matriz[fila][columna] == null) {
	                    matriz[fila][columna] = c;
	                }
	            }
	        }
	    }

	    /**
	     * Devuelve el índice de columna según la valoración.
	     * La valoración va de 0 a 5 estrellas.
	     * 4,5+ -> 1, 4+ -> 2, 3,5+ -> 3, 2,5+ -> 4
	     */
	    private int obtenerColumnaValoracion(double valoracion) {
	        if (valoracion >= 4.5) return 1;
	        if (valoracion >= 4.0) return 2;
	        if (valoracion >= 3.5) return 3;
	        if (valoracion >= 2.5) return 4;
	        return -1; // por debajo de 2,5 estrellas no se muestra
	    }

	    @Override
	    public int getRowCount() {
	        if (matriz == null) return 0;
	        return matriz.length;
	    }

	    @Override
	    public int getColumnCount() {
	        return lTitulos.size();
	    }

	    @Override
	    public String getColumnName(int column) {
	        return lTitulos.get(column);
	    }

	    @Override
	    public boolean isCellEditable(int row, int column) {
	        return false;
	    }

	    @Override
	    public Object getValueAt(int row, int column) {
	        return matriz[row][column];
	    }
	}