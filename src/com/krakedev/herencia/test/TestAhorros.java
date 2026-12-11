package com.krakedev.herencia.test;

import com.krakedev.herencia.Hija;
import com.krakedev.herencia.Hijo;
import com.krakedev.herencia.Padre;

public class TestAhorros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Padre p = new Padre(7,9,"Luis");
		p.ahorrar(55);
		System.out.println(p);
		
		Hija hja = new Hija(8,2, "Jose");
		hja.ahorrar(55);
		System.out.println(hja);
		
		Hijo hjo = new Hijo(9,12,59, "Alberto");
		hjo.ahorrar(55);
		System.out.println(hjo);
		
		
	}

}
