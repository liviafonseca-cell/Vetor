package vetor;

import java.util.Scanner;

public class Atividade3 {
	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);

		int vetorA[] = new int[5];
		int vetorB[] = new int[5];
		int vetorC[] = new int[5];

		System.out.println("Informe 5 valores para o vetorA");
		for (int i = 0; i < vetorA.length; i++) {
			System.out.println("Informe o valor" + i + "..: ");
			vetorA[i] = ler.nextInt();

		}
		System.out.println("Informe 5 valores para o vetorB");
		for (int i = 0; i < vetorB.length; i++) {
			System.out.println("Informe o valor" + i + "..: ");
			vetorB[i] = ler.nextInt();

		}
		for (int i=0; i < vetorC.length; i++) {
			vetorC[i] = vetorA[i] + vetorB[i]; 
			System.out.println(vetorC[i]);
		}
	

		ler.close();
	}
  

    
}

