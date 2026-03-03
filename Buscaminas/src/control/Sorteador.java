package control;

import modelo.Casilla;
import modelo.Coordenada;
import modelo.Densidad;
import modelo.Tablero;

public class Sorteador {
	
	public void sortearMinas(Tablero tablero) {
		int cantidadCasillas = getTotalCasillas(tablero.getCasillas());
		int totalMinas = getTotalMinas(cantidadCasillas, tablero.getDensidad());
		for (int i = 0; i < totalMinas; i++) {
			boolean mina;
			do {
				
				Coordenada coordenada = sortearPosicion(tablero.getDificultad().getSize());
				mina = tablero.isMina(coordenada);
				if (!mina) {
					tablero.setMina(coordenada);
				}
			} while (mina);
		}
	}

	private Coordenada sortearPosicion(int size) {
		// TODO Auto-generated method stub
		return null;
	}

	private int getTotalMinas(int cantidadCasillas, Densidad densidad) {
		// TODO Auto-generated method stub
		return 0;
	}

	private int getTotalCasillas(Casilla[][] casillas) {
		// TODO Auto-generated method stub
		return 0;
	}
}
