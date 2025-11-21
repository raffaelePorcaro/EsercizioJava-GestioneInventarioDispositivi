package it.raffaele.enumerazione;

import it.raffaele.interfacce.Numeratore;

public enum SistemiOperativi implements Numeratore{
	
	WINDOWS,
	macOS,
	Linux,
	Android,
	iOS;

	@Override
	public void stampaSistemaOperativo() {
		System.out.println("Sistema Operativo : " + this.name());

	}

	
}
