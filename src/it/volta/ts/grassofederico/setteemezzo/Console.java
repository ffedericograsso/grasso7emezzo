package it.volta.ts.grassofederico.setteemezzo;

import java.util.Scanner;

import it.volta.ts.grassofederico.setteemezzo.business.BusinessCarte;
import it.volta.ts.grassofederico.setteemezzo.util.Util;

public class Console {
	
	private Scanner scanner;
	private BusinessCarte bis;
	
	//----------------------------------------------------------------------------

	
	public Console() {
		scanner = new Scanner(System.in);
		bis = new BusinessCarte();
	}
	
	//----------------------------------------------------------------------------
	
	public void execute() {
		menu();
	}
	
	//----------------------------------------------------------------------------
	
	public void menu() {
		bis.mischiaMazzo();
		String msg = "[p]PESCA CARTA \n[v]VISUALIZZA PUNTEGGIO TOTALE \n[m]MESCOLA MAZZO \n[t]TERMINA GIOCO \nINSERISCI SCELTA--> ";
		boolean ok = false;
		String scelta;
		
		while(!ok) {
			//bis.stampaCarte();
			scelta = Util.readString(scanner, msg);
			switch(scelta) {
				case "p": ok = pescaCarta(); break;
				case "v": mostraValori(bis.getValore()); break;
				case "m": bis.mischiaMazzo(); break;
				case "t": ok = true;
			}
		}
		
	}
	
	//----------------------------------------------------------------------------
	
	public boolean pescaCarta() {
		String scelta;
		
		String msg = bis.pescaCarta();
		
		System.out.println(msg);
		
		if(msg.contains("PERSO") || msg.contains("VINTO")) {
			String mess = "[s]SI \n[n]NO \nVUOI RIGIOCARE?";
			scelta = Util.readString(scanner, mess);
			if(scelta.contains("s")) {
				bis.setValore(0);
				bis.setContCarte(0);
				bis.resetCarte();
				bis.mischiaMazzo();
				return false;
			}else
				return true;
			
		}else 
			return false;
		
	}
	
	//----------------------------------------------------------------------------
	
	public void mostraValori(double valori) {
		System.out.println("PUNTEGGIO TOTALE-->"+valori);
	}
	
	
}
