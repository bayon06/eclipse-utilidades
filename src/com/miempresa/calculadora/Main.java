package com.miempresa.calculadora;

public class Main {

	public static void main(String[] args) {
		Calculadora calc=new Calculadora();
//		System.out.println("El resultado es: "+calc.sumar(10, 5));
		int suma=calc.sumaAcumulada(3);
		System.out.println("La suma acumulada de 3 es: "+suma);
	}

}
