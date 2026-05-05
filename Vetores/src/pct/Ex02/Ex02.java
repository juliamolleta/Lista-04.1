package pct.Ex02;

import java.util.Scanner;

public class Ex02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner receba= new Scanner (System.in);
		
    	int[]vetor= {15,15,15,5,5};
       
    int soma=0;
		
    for (int i=0; i< vetor.length; i++) {
		soma+=vetor[i];
		
		}
		
		System.out.println("a soma dos numeros é: " + soma);
	
	}
	}

