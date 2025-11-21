package it.raffaele.Model;

import it.raffaele.enumerazione.SistemiOperativi;

public class Smartphone extends Dispositivo {

	private int dimensioneSchermo;
	private int fotocameraPixels;
	private int batteria;
	
	
	
	
	public Smartphone() {}

	
	
	public Smartphone(String nome, String modello , SistemiOperativi sistemiOperativi,int dimensioneSchermo, int fotocameraPixels, int batteria) {
		super(nome,modello,sistemiOperativi);
		this.dimensioneSchermo = dimensioneSchermo;
		this.fotocameraPixels = fotocameraPixels;
		this.batteria = batteria;
	}



	public int getDimensioneSchermo() {
		return dimensioneSchermo;
	}




	public void setDimensioneSchermo(int dimensioneSchermo) {
		this.dimensioneSchermo = dimensioneSchermo;
	}




	public int getFotocameraPixels() {
		return fotocameraPixels;
	}




	public void setFotocameraPixels(int fotocameraPixels) {
		this.fotocameraPixels = fotocameraPixels;
	}




	public int getBatteria() {
		return batteria;
	}




	public void setBatteria(int batteria) {
		this.batteria = batteria;
	}


	
	
	@Override
	public void mandaMessaggio() {
		System.out.println("Hai mandato un messaggio con : " + this.getModello() );
		
		
	}

	@Override
	public void inserisciPeriferica() {
		System.out.println("Non puoi inserire una periferica in uno smarthphone");
		
	}



	@Override
	public String toString() {
		return super.toString() + "[dimensioneSchermo=" + dimensioneSchermo + ", fotocameraPixels=" + fotocameraPixels
				+ ", batteria=" + batteria + "]";
	}







}
