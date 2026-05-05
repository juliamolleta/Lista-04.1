package PctEx04;

public class Ex04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int [] numeros = {1,2,3,4,5,6,7,8};
		int pares =numeros [0];
		
		for (int i=0; i< numeros.length; i++) {
			if (numeros[i] %2 ==0) {
		pares++;
			}
			}
		System.out.println("os numeros pares são " +pares);
	}
}
		

