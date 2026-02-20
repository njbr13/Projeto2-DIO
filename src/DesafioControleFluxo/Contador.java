package DesafioControleFluxo;

import java.util.Scanner;

public class Contador {
    public static void main(String[] args) {

        int num1, num2;
        Scanner scanner = new Scanner(System.in);

        num1 = scanner.nextInt();
        num2 = scanner.nextInt();

        try{
            Iterações(num1, num2);
        }catch (ParametrosInvalidosException e){
            System.out.println((e.getMessage()));
        }

    }

   public static void Iterações(int num1, int num2)throws ParametrosInvalidosException{

       if(num2 < num1){

           throw new ParametrosInvalidosException(num1, num2);
       }else{
           int tam = num2 - num1;
           for(int i = 0;i < tam; i++){
               System.out.println("Imprimindo o número " +(i+1));
           }
       }

    }
}