package it.raffaele.Main;
import it.raffaele.Model.Computer;
import it.raffaele.Model.Dispositivo;
import it.raffaele.Model.GestioneInventario;
import it.raffaele.Model.Smartphone;
import it.raffaele.enumerazione.SistemiOperativi;

public class Main {

	public static void main(String[] args) {

	    GestioneInventario inventario = new GestioneInventario();

		
		Dispositivo computer = new Computer("Raffy PC","Dell XPS 15","92.168.1.4",SistemiOperativi.WINDOWS,"16GB", "AMD ryzen5 3600 6-Core Processor", "AMD Radeon RX 7600");
		Dispositivo smartphone = new Smartphone("Raffy Phone","Xperia Nova 12",SistemiOperativi.Android, 7 , 64 , 4500);
		
		
		metodoStatico(computer);
		metodoStatico(smartphone);
		
		System.out.println("");
		
		System.out.println(computer);
		System.out.println(smartphone);
		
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
