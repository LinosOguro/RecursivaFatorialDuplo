package view;

import controller.FatorialDuploController;
import java.util.Scanner;

public class FatorialDuplo {

	public static void main(String[] args) {
		FatorialDuploController fd = new FatorialDuploController();
		Scanner ler = new Scanner(System.in);
		
		int n = 0;
		
		do {
		System.out.println("Insira um valor");
		n = ler.nextInt();
		
		if (n % 2 == 0) {
			System.err.println("O número precisa ser ímpar");
		}
		} while(n % 2 == 0);
		
		int resultado = fd.fatorial(n);
		System.out.println("O fatorial duplo do número é: " + resultado);
		
		ler.close();
	}
}
