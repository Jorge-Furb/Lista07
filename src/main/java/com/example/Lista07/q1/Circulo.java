package com.example.Lista07.q1;

public class Circulo implements Figura {
	
	private static final double PI = 3.14;
	private double raio;
	
	public Circulo(double raio) {
		if(raio<=0) {
			throw new IllegalArgumentException("Erro");
		}
		this.raio=raio;
	}

	@Override
	public double calcularArea() {
		
		return PI*raio*raio;
	}
	
}
