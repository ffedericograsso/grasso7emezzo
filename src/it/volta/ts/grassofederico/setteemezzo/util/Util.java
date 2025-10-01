package it.volta.ts.grassofederico.setteemezzo.util;

import java.util.Scanner;

public class Util {
	
	public static String readString(Scanner scanner,String mess) {
		boolean ok = false;
		
		String scritta = "";
		
		while(scritta.length()!=1 || !ok) {
			System.out.print(mess);
			scritta=scanner.nextLine().trim();
			if(scritta.contains("m"))
				ok = true;
			else {
				if(scritta.contains("p"))
					ok = true;
				else {
					if(scritta.contains("t"))
						ok = true;
					else {
						if(scritta.contains("v"))
							ok = true;
						else {
							if(scritta.contains("s"))
									ok = true;
							else {
								if(scritta.contains("n"))
									ok  = true;
							}
						}
					}
				}
			}
			
			if(ok == false || scritta.length()!=1)
				System.out.println("ERRORE");
			
		}
		
		return scritta;
		
	}
	
	//-------------------------------------------------------------------------

	public static int readInt(Scanner scanner,int minVal,int maxVal,String mess) {
	
		System.out.print(mess);
		
		int scelta = minVal - 1;
		
		while(scelta<minVal || scelta>maxVal) {
			String valore = scanner.nextLine();
			try {
				scelta = Integer.parseInt(valore);
				if(scelta < minVal || scelta > maxVal)
					System.out.println("---ERRORE---");
			}catch(NumberFormatException e) {
				System.out.println("---ERRORE---");
			}
			
		}
		
		return scelta;
		
	}
}
