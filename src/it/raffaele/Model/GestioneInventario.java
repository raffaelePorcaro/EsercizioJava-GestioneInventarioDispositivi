package it.raffaele.Model;

import java.util.ArrayList;

public class GestioneInventario {
	
	
	private ArrayList<Dispositivo> inventario = new ArrayList<>();

	
	
	public ArrayList<Dispositivo> getInventario() {
		return inventario;
	}


	public void setInventario(ArrayList<Dispositivo> inventario) {
		this.inventario = inventario;
	}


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
	
	
	public void stampaInventario() {
		System.out.println("INVENTARIO:");
		
		for(Dispositivo d : inventario) {
			 System.out.println(d);
		}
	}
}







