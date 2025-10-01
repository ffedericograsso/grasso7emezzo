package it.volta.ts.grassofederico.setteemezzo.bean;

import it.volta.ts.grassofederico.setteemezzo.enumeration.Numero;
import it.volta.ts.grassofederico.setteemezzo.enumeration.Seme;

public class Carte {
	
	private Numero valore;
	private Seme tipo;
	private double posizione;
	private boolean pescato;
	
	//----------------------------------------------------------------------------
	
	public Carte(Numero valore,Seme tipo,double posizione) {
		this.valore = valore;
		this.tipo = tipo;
		this.posizione = posizione;
		pescato = false;
	}
	
	//----------------------------------------------------------------------------


	public Numero getValore() {
		return valore;
	}

	public void setValore(Numero valore) {
		this.valore = valore;
	}

	public Seme getTipo() {
		return tipo;
	}

	public void setTipo(Seme tipo) {
		this.tipo = tipo;
	}
	
	public double getPosizione() {
		return posizione;
	}

	public void setPosizione(double posizione) {
		this.posizione = posizione;
	}

	public boolean isPescato() {
		return pescato;
	}

	public void setPescato(boolean pescato) {
		this.pescato = pescato;
	}
	
	//----------------------------------------------------------------------------
	

	public String toString() {
		return "CARTA [valore=" + valore + ", tipo=" + tipo + "]";
	}
	
}
