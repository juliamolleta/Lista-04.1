package Pctex03;

import java.util.Scanner;

public class Ex03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner receba= new Scanner (System.in);
		int [] numeros = {1,2,3,4,5,6,};
		int maior =numeros [0];
		 for (int i=0; i< numeros.length; i++) {
		
		if (numeros[i] > maior) {
			maior= numeros[i];
		}
		
		
		 }	
		 System.out.println("o numero maior é " + maior);
	}

	}
