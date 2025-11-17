package Questoes.Questao02;

import Exceptions.illegalArgumentException;

public class MathUtils {

    public static int calcularFatorial(int n) throws illegalArgumentException {
        if(n < 0){
            throw new illegalArgumentException("O fatorial não é definido como um número negativo!");
        }
        if(n == 0 || n == 1){
            return 1;
        }

        int resultado = 1;
        for (int i = 1; i <= n; i++){
            resultado = resultado * i;
        }
        return resultado;
    }

    public static int verificarPrimo(int n){
        for(int i = 1; i <= n; i++ ){
            boolean primo = true;

            for(int j =2; j < i; j++){
                if(i % j == 0){
                    primo = false;
                    break;
                }
            }
            if(primo){
                System.out.println("Seu número é primo");
                break;
            }
            break;
        }
        if(n == 1){
            System.out.println("O número não é primo e nem composto!");
        }
        return n;
    }
}
