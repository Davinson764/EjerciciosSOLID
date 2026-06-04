public class Main {

    public static void main(String[] args) {

        Aguila aguila = new Aguila("Aguila Real");
        Pinguino pinguino = new Pinguino("Pinguino Emperador");

        aguila.comer();
        aguila.volar();

        System.out.println("----------------");

        pinguino.comer();
        pinguino.dormir();
    }
}