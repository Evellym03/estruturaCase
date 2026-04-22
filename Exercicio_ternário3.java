package estruturaCase;

import java.util.Scanner;

public class Exercicio_ternário3 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

        double salario, bonus;
        int anos;

        System.out.print("Informe o salário: ");
        salario = ler.nextDouble();

        System.out.print("Informe os anos na empresa: ");
        anos = ler.nextInt();

        bonus = anos <= 3 ? salario * 0.05 : salario * 0.07;

        System.out.println("Bônus: " + bonus);

        ler.close();

	}

}
