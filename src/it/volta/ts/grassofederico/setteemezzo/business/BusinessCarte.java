package it.volta.ts.grassofederico.setteemezzo.business;

import it.volta.ts.grassofederico.setteemezzo.bean.Carte;
import it.volta.ts.grassofederico.setteemezzo.enumeration.Numero;
import it.volta.ts.grassofederico.setteemezzo.enumeration.Seme;

public class BusinessCarte {
	
	private double valore;
	private Carte carte[];
	private int contCarte;
	
	//----------------------------------------------------------------------------
	
	public BusinessCarte() {
		carte = new Carte[40];
		int i = 0;
		int j = 0;
		int val = 1; 
		for(int y = 0;y < 4;y++) {
			j = 0;
			val = 1;
			while(i < ((y+1)*10)) {	
				if(val > 7)
					carte[i] = new Carte(Numero.values()[j],Seme.values()[y],0.5);
				else
					carte[i] = new Carte(Numero.values()[j],Seme.values()[y],val);
				i++;
				j++;
				val++;
			}
			
		}
		valore = 0;
		contCarte = 0;
		
	}
	
	//----------------------------------------------------------------------------

	public double getValore() {
		return valore;
	}

	public void setValore(double valore) {
		this.valore = valore;
	}
	
	
	public int getContCarte() {
		return contCarte;
	}

	public void setContCarte(int contCarte) {
		this.contCarte = contCarte;
	}

	//----------------------------------------------------------------------------
	
	public void mischiaMazzo() {
		Carte salva;
		for(int i = 0; i < carte.length - 1; i++) {
			int y = (int)(Math.random()*(i+1));
			salva = carte[i];
			carte[i] = carte[y];
			carte[y] = salva;
		}
		contCarte = 0;
		
	}
	
	//---------------------------------------------------------------------------
	
	public String pescaCarta() {
		String msg;
		if(carte[contCarte].isPescato() == false) {
			valore = valore + carte[contCarte].getPosizione();
			if(valore > 7.5)
				msg = "HAI PESCATO "+carte[contCarte].toString()+",HAI PERSO";
			else {
				if(valore == 7.5)
					msg = "HAI PESCATO "+carte[contCarte].toString()+",HAI VINTO!";
				else
					msg = "HAI PESCATO "+carte[contCarte].toString();
			}
			carte[contCarte].setPescato(true);
			contCarte++;
		}else {
			msg = pescaCarta();
		}
		return msg;
		
	}
	
	//----------------------------------------------------------------------------
	
	public void resetCarte() {
		for(int i = 0; i < carte.length; i++) {
			if(carte[i].isPescato() == true)
				carte[i].setPescato(false);
		}
	}

}
