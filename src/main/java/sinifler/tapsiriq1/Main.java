package sinifler.tapsiriq1;

public class Main {
    public static void main(String[] args) {
        Rectangle duzbucaq1 = new Rectangle(7, 12);
        Rectangle duzbucaq2 = new Rectangle(14, 20);
        Rectangle duzbucaq3 = new Rectangle(4, 4);

        System.out.println("Birinci duzbucaqli ");
        duzbucaq1.printInfo();
        System.out.println();

        System.out.println("Ikinci duzbucaqli ");
        duzbucaq2.printInfo();
        System.out.println();

        System.out.println("Ucuncu duzbucaqli ");
        duzbucaq3.printInfo();
        System.out.println();
        System.out.println("\n");
    }
}