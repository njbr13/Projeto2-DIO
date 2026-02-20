package ProcessoSeletivo;

import java.util.HashMap;

public class SelecionandoCandidatos {

    HashMap <String,Integer> imprimir = new HashMap<>();
    public Integer selecionarCandidatos(String candidato, double valor1){

        int cont = 1;
            if(valor1 <= 2000){
                System.out.println("Você foi selecionado.Parabéns!" +candidato);
                cont++;
                imprimir.put(candidato, 1);
            }
            else{
                System.out.println("Você não foi selecionado. Fique atento a abertura de nossos processos seletivos");
                imprimir.put(candidato, 0);
            }
            if(cont == 5){
                System.out.println("Número de candidatos preenchidos");
                return 0;
            }
            return 0;
    }
}