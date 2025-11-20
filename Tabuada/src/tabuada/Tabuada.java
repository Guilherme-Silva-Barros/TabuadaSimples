package tabuada;

import java.util.Scanner;

public class Tabuada {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Digite um número:");
		int n = s.nextInt();
		
		for(int i=0;i<=10;i++) {
			int tab = n*i;
			System.out.println(n+"*"+i+"="+tab);
		}

	}

}
