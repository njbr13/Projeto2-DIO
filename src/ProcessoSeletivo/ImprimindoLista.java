package ProcessoSeletivo;

public  class ImprimindoLista {
    int valor;
    public void ImprimirLista( String [] candidatos, SelecionandoCandidatos lista){

        System.out.println("Candidatos Aprovados:");
        for(String candidato : candidatos){
            valor = lista.imprimir.get(candidato);
            if(valor  == 1 ){
                System.out.println(candidato);
            }
        }


    }

}
