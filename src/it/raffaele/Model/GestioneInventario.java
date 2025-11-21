package it.raffaele.Model;

import java.util.ArrayList;

public class GestioneInventario {
	
	ArrayList<Dispositivo> inventario = new ArrayList<>();

	
	
	public void aggiungiDispositivo(Dispositivo d) {
		inventario.add(d);
		System.out.println("Il dispositivo /" + d.getModello() + "/ è stato aggiunto all'inventario");
		
	}
	
	
	
	public void rimuoviDispositivo(Dispositivo d) {
		inventario.remove(d);
		System.out.println("Il dispositivo /" + d.getModello() + "/ è stato rimosso all'inventario");

	}



	public void stampaDettagliDispositivo(Dispositivo d) {
	    System.out.println(d.toString());
	    
	}

}







