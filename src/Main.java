import modules.Abonament;

public class Main {
    public static void main(String[] args) {
        Abonament abonament1 = new Abonament();
        System.out.println(abonament1.getTip());
        System.out.println(abonament1.getDurata());
        System.out.println(abonament1.getPret());
        System.out.println(abonament1.getStare());

        abonament1.setTip("VIP");
        abonament1.setDurata(12);
        abonament1.setPret(1500);
        abonament1.setStare(true);


        System.out.println("Persoana cu " + abonament1.getTip() + " abonament " + " cu durata de " + abonament1.getDurata() + " ani " + " pretul de " + abonament1.getPret() + " MDL " + " este " + abonament1.getStare());
    }
}


