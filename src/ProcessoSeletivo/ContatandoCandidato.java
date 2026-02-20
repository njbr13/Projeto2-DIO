package ProcessoSeletivo;
import java.util.concurrent.ThreadLocalRandom;

public class ContatandoCandidato {


    boolean ligacao(){


        for(int i = 0;i < 3;i++){
            int numAleatorio = ThreadLocalRandom.current().nextInt(0, 10);
            if(numAleatorio % 2 == 0){
                return true;
            }
        }
        return false;
    }

    public void ContatarCandidato(String [] candidatos, SelecionandoCandidatos contatar){

        int cont = 0;

        for(String candidato : candidatos){

            int valor = contatar.imprimir.get(candidato);

            if(valor == 1){
                boolean resultado = ligacao();
                if(resultado){
                    System.out.println("Conseguimos contatar o candidato: "+candidato);
                }
                else{
                    System.out.println("Não conseguimos contatar o candidato: "+candidato);
                    cont++;
                    if(cont == 3){
                        System.out.println("Infelizmente desistimos de você. Contatamos por 3 vezes e nenhum retorno.");
                        break;
                    }
                }
            }
        }
    }
}
