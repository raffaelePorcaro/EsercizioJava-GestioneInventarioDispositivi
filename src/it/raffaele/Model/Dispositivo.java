package it.raffaele.Model;

import it.raffaele.enumerazione.SistemiOperativi;

public abstract class Dispositivo {
	
	private String nome;
	private String modello;
	private SistemiOperativi sistemiOperativi;
	

	public Dispositivo() {}


	public Dispositivo(String nome, String modello,SistemiOperativi sistemaOperativo) {
		this.nome = nome;
		this.modello = modello;
		this.sistemiOperativi = sistemaOperativo;
	}
	

	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}


	public String getModello() {
		return modello;
	}


	public void setModello(String modello) {
		this.modello = modello;
	}


	
	public SistemiOperativi getSistemaOperativo() {
		return sistemiOperativi;
	}


	public void setSistemaOperativo(SistemiOperativi sistemaOperativo) {
		this.sistemiOperativi = sistemaOperativo;
	}


	
	public abstract void inserisciPeriferica();
	
	
	public abstract void mandaMessaggio();
	

@Override
	public String toString() {
		return "[nome=" + nome + ", modello=" + modello + ", indirizzoIP=" + "]";
	}


}
