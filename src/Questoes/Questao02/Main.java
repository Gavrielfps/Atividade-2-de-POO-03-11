package Questoes.Questao02;

import Exceptions.illegalArgumentException;

import java.util.Scanner;

import static Questoes.Questao02.MathUtils.calcularFatorial;
import static Questoes.Questao02.MathUtils.verificarPrimo;

public class Main {

    public static void main(String[] args) throws illegalArgumentException {
        Scanner input = new Scanner (System.in);

        System.out.println("Digite um numero: ");
        int num = input.nextInt();

        System.out.println("Digite um numero para verificação: ");
        int numPrimo = input.nextInt();

        int primo = verificarPrimo(numPrimo);

        int fatorial = calcularFatorial(num);
        System.out.println("A fatorial do: " + num + " é: " + fatorial);

    }

}
