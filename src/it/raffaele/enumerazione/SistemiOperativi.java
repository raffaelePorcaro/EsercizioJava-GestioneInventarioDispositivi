package it.raffaele.enumerazione;

import it.raffaele.interfacce.Numeratore;

public enum SistemiOperativi implements Numeratore{
	
	WINDOWS,
	MACOS,
	LINUX,
	ANDROID,
	IOS;

	@Override
	public void stampaSistemaOperativo() {
		System.out.println("Sistema Operativo : " + this.name());

	}
}
