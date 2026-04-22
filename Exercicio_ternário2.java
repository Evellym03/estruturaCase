package estruturaCase;

import java.util.Scanner;

public class Exercicio_ternário2 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
        double a;

        System.out.print("Informe um valor: ");
        a = ler.nextDouble();

        System.out.println((a % 5 == 0) 
            ? "O número " + a + " é múltiplo de 5"
            : "O número " + a + " não é múltiplo de 5");

        ler.close();
    }
}