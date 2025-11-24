package it.raffaele.Main;
import java.util.ArrayList;

import it.raffaele.Model.Computer;
import it.raffaele.Model.Dispositivo;
import it.raffaele.Model.GestioneInventario;
import it.raffaele.Model.Smartphone;
import it.raffaele.enumerazione.SistemiOperativi;

public class Main {

	public static void main(String[] args) {

		
	    GestioneInventario inventario = new GestioneInventario();

		
		Dispositivo computer = new Computer("Raffy PC","Dell XPS 15","92.168.1.4",SistemiOperativi.WINDOWS,"16GB", "AMD ryzen5 3600 6-Core Processor", "AMD Radeon RX 7600");
		Dispositivo smartphone = new Smartphone("Raffy Phone","Xperia Nova 12",SistemiOperativi.ANDROID, 7 , 64 , 4500);
		
		
		metodoStatico(computer);
		metodoStatico(smartphone);
		
		System.out.println("");

		inventario.aggiungiDispositivo(computer);
		inventario.aggiungiDispositivo(smartphone);
		
		System.out.println("");

		inventario.rimuoviDispositivo(smartphone);
		inventario.rimuoviDispositivo(computer);
		
		
		System.out.println("");

		SistemiOperativi.WINDOWS.stampaSistemaOperativo();
	
		System.out.println("");

		inventario.stampaDettagliDispositivo(computer);
		inventario.stampaDettagliDispositivo(smartphone);		
		
		System.out.println("");
		
		inventario.aggiungiDispositivo(smartphone);
		inventario.aggiungiDispositivo(smartphone);
		inventario.aggiungiDispositivo(computer);
		inventario.aggiungiDispositivo(computer);
		inventario.aggiungiDispositivo(smartphone);
		
		System.out.println("");
		
		
		inventario.stampaInventario();
		
		System.out.println("");
		
		inventario.rimuoviDispositivo(smartphone);
		
		System.out.println("");
		inventario.stampaInventario();
		
		calcolaSistemiOperativi(inventario);

	}
	
  

	public static void calcolaSistemiOperativi(GestioneInventario inventario) {
		int android = 0, window = 0 , ios = 0, linux = 0, macos = 0;
		
			for(Dispositivo d : inventario.getInventario()){
				switch(d.getSistemaOperativo()) {
				case ANDROID -> android++;
				case WINDOWS -> window++;
				case IOS -> ios++;
				case LINUX -> linux++;
				case MACOS -> macos++;
			}
		}
			
			System.out.println("");
			System.out.println("SistemiOperativi");
			System.out.println("Android: " + android + "\nwindow: " + window  + "\nios : " + ios + "\nlinux: " +linux + "\nMacos: " + macos);
	  }



	
	
	
	
	public static void metodoStatico(Dispositivo d) {
		if (d instanceof Computer) {
	        Computer c = (Computer) d;
	        c.inserisciPeriferica();
	    
	    } else if (d instanceof Smartphone) {
	        Smartphone s = (Smartphone) d;
	        s.mandaMessaggio();
	    
	    } else {
	        System.out.println("Non è ne un computer ne uno smartphone");
	    }
	}
}
