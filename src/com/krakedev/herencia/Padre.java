package com.krakedev.herencia;

public class Padre {
	private int defectos;
	private int virtudes;
	private double totalAhorrado;

//	public Padre() {
//		System.out.println("SOY ELC ONSTRUCTOR VACIO DEL PADRE");
//	}

	public Padre(int virtudes, int defectos) {
		this.virtudes = virtudes;
		this.defectos = defectos;
	}
	
	
	
	public double getTotalAhorrado() {
		return totalAhorrado;
	}

	public void setTotalAhorrado(double totalAhorrado) {
		this.totalAhorrado = totalAhorrado;
	}

	public int getDefectos() {
		return defectos;
	}

	public void setDefectos(int defectos) {
		this.defectos = defectos;
	}

	public int getVirtudes() {
		return virtudes;
	}

	public void setVirtudes(int virtudes) {
		this.virtudes = virtudes;
	}

	public void imprimir() {

		System.out.println("VIRTUDES: " + virtudes);
		System.out.println("DEFECTOS: " + defectos);

	}

	public void guardarSecreto() {
		System.out.println("ESTO NO SE HEREDA");
	}
	
	public void ahorrar(double monto) {
		totalAhorrado += monto;
	}

	@Override
	public String toString() {
		return "Padre [defectos=" + defectos + ", virtudes=" + virtudes + ", totalAhorrado=" + totalAhorrado + "]";
	}

}
