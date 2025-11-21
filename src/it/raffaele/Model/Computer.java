package it.raffaele.Model;

import it.raffaele.enumerazione.SistemiOperativi;

public class Computer extends Dispositivo{

	
	private String ram;
	private String cpu;
	private String gpu;
	private String indirizzoIP;
	
	
	
	
	public Computer() {}


	public Computer(String nome, String modello, String indirizzoIP, SistemiOperativi sistemiOperativi, String ram, String cpu, String gpu) {
		super(nome,modello,sistemiOperativi);
		this.ram = ram;
		this.cpu = cpu;
		this.gpu = gpu;
		this.indirizzoIP = indirizzoIP;
	}


	public String getRam() {
		return ram;
	}


	public void setRam(String ram) {
		this.ram = ram;
	}


	public String getCpu() {
		return cpu;
	}


	public void setCpu(String cpu) {
		this.cpu = cpu;
	}


	public String getGpu() {
		return gpu;
	}


	public void setGpu(String gpu) {
		this.gpu = gpu;
	}

	
	

	

	public String getIndirizzoIP() {
		return indirizzoIP;
	}


	public void setIndirizzoIP(String indirizzoIP) {
		this.indirizzoIP = indirizzoIP;
	}


	@Override
	public void inserisciPeriferica() {
		System.out.println("Hai inserito una periferica a: " +this.getModello());

	}


	//
	@Override
	public void mandaMessaggio() {
		System.out.println("Hai inviato un messaggio con: "+ this.getModello());
	}


	@Override
	public String toString() {
		return super.toString() + "[ram=" + ram + ", cpu=" + cpu + ", gpu=" + gpu + ", indirizzoIP=" + indirizzoIP + "]";
	}

	
	

}
