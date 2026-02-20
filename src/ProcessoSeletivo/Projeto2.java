package ProcessoSeletivo;

import java.util.Map;
import java.util.Scanner;
import java.util.HashMap;

public  class Projeto2 {

    public static void main(String [] args){
        double salPretendido;
        String [] candidatos = {"Ana", "Joao", "Marcio", "Luana", "Selma"};
        AnalisandoCandidatos analisar = new AnalisandoCandidatos();
        HashMap<String, Double> mapa = new HashMap<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bem Vindo ao processo seletivo de nossa empresa.");


        for(String candidato : candidatos){
            System.out.print("Nosso salário base ofertamos em R$ 2000 reais. Qual o seu salario pretendido " +candidato+ "? ");
            salPretendido = scanner.nextDouble();
            mapa.put(candidato, salPretendido);
            System.out.println("Salario pretendido do(a) " +candidato+ " é: " +mapa.get(candidato));
            analisar.analisarCandidato(salPretendido);
        }

        System.out.println("Resultado dos selecionados do nosso processo seletivo:");
        SelecionandoCandidatos selecionados = new SelecionandoCandidatos();
        for(String candidato : candidatos){
            double valor = mapa.get(candidato);
            selecionados.selecionarCandidatos(candidato, valor);
        }

        ImprimindoLista imprimindoLista = new ImprimindoLista();
        imprimindoLista.ImprimirLista(candidatos, selecionados);

        ContatandoCandidato contatandoCandidato = new ContatandoCandidato();
        contatandoCandidato.ContatarCandidato(candidatos, selecionados);

        scanner.close();
        }
}

