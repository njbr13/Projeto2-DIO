package DesafioControleFluxo;

public class ParametrosInvalidosException extends Exception{
    public  ParametrosInvalidosException(int num, int num2){
        super("O primeiro numero :" +num + " é maior que o segundo numero:" + num2);
    }
}
