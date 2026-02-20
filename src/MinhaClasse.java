public class MinhaClasse {
    public static void main(String[] args) {
        System.out.println("Iniciou o programa no método main");
        a();
        System.out.println("Terminou o programa no método main");
    }
   static void a (){
       System.out.println("Voce está no método a");
        b();
       System.out.println("Você terminou o método a");
   }

    static void b (){
        System.out.println("Voce está no método b");
        for(int i = 0; i <= 4;i++){
            System.out.println(i);
        }
         c();
        System.out.println("Você terminou o método b");
    }

    static void c (){
        System.out.println("Voce está no método c");
        Thread.dumpStack();
        System.out.println("Você terminou o método c");
    }
}
