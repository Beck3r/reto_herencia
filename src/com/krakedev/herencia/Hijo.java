package com.krakedev.herencia;

public class Hijo extends Padre {

	private int juguetes;

	public Hijo(int virtudes, int defectos, int juguetes, String nombre) {
		super(virtudes, defectos,nombre);
		this.juguetes = juguetes;
	}
	
	@Override
	public void ahorrar(double monto) {
		super.ahorrar(monto*0.5);
	}
	

	@Override
	public String toString() {
		return "Hijo [virtudes= " + getVirtudes() + "]" + "Hijo [defectos= " + getDefectos() + "]" + "Hijo [juguetes= "
				+ juguetes + ", totalAhorrado=" + getTotalAhorrado() +"]"+ ", nombrePadre= " + getNombre()+ "]";
	}

}
