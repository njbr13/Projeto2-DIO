package ProcessoSeletivo;

public class AnalisandoCandidatos {
    public void analisarCandidato(double salPretendido){
        if(salPretendido > 2000){
            System.out.println("Ligar para o candidato");
        }
        else if(salPretendido == 2000){
            System.out.println("Ligar para o candidato oferecendo contra-proposta");
        }
        else{
            System.out.println("Aguardando resultado dos demais candidatos");
        }
    }
}
