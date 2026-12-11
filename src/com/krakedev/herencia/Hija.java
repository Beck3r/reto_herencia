package com.krakedev.herencia;

public class Hija extends Padre {
	
	public Hija(int virtudes, int defectos) {
		super(virtudes, defectos);
	}
	
	public void escucharOzzyOsbourne() {
		System.out.println("Escuchando MAMA I´M COMING HOME");
	}

	@Override
	public String toString() {
		return "DEFECTOS: "+ getDefectos() + "VIRTUDES: "+ getVirtudes()+ ", totalAhorrado=" + getTotalAhorrado();
	}
	
	
}
