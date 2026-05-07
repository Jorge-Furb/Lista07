package com.example.Lista07.q1;

public class Retangulo implements Figura
{
	private double largura;
	private double altura;
	public Retangulo(double largura, double altura) {
		super();
		if(largura<=0||altura<=0) {
			throw new IllegalArgumentException("Medidas Invalidas");
		}
			this.largura = largura;
			this.altura = altura;
	}
	@Override
	public double calcularArea() {
		return largura*altura;
	}
	
	
}
