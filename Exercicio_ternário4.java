package estruturaCase;

import java.util.Scanner;

public class Exercicio_ternário4 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

        int ano;

        System.out.print("Informe o ano: ");
        ano = ler.nextInt();

        String resultado = (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)
                ? "Ano bissexto"
                : "Não é bissexto";

        System.out.println(resultado);
        ler.close();

	}

}
