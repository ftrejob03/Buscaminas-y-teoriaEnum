package modelo;

import java.awt.List;

import control.Sorteador;

public class Tablero {
	private Dificultad dificultad;
	private Densidad densidad;
	private Casilla[][] casillas;
	
//	Cuando una clase control X, quiera crear el tablero
	public Tablero(Dificultad dificultad, Densidad densidad) {
		super();
		this.dificultad = dificultad;
		this.densidad = densidad;
		crearCasillas();
		new Sorteador().sortearMinas(this);
	}


	private void sortearMinas() {
		
	}


	private void crearCasillas() {
		casillas = new Casilla[dificultad.getSize()][dificultad.getSize()];
		
	}


	public Dificultad getDificultad() {
		return dificultad;
	}


	public Densidad getDensidad() {
		return densidad;
	}


	public Casilla[][] getCasillas() {
		return casillas;
	}


	public boolean isMina(Coordenada coordenada) {
		// TODO Auto-generated method stub
		return false;
	}


	public void setMina(Coordenada coordenada) {
		// TODO Auto-generated method stub
		
	}	
	
}
