package aula03Variaveis;

import java.util.Scanner;

public class Conversor {

	public static void main(String[] args) {
	
		Scanner ler = new Scanner(System.in);
		double celsius, fahrenheit, kelvin;
		
		System.out.println("=== Bem vindo ao Conversor de temperatura!! ===");
		System.out.println("Informe o valor da temperatura em Fahrenheit");
		fahrenheit = ler.nextDouble();
		
		celsius = ((fahrenheit-32)*5)/9;
				
		System.out.println("Seu valor em graus celsius é " + celsius);
		ler.close();
	}

}
