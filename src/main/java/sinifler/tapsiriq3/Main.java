package sinifler.tapsiriq3;

public class Main {
    public static void main(String[] args) {
        BankAccount hesab1 = new BankAccount("Leyla", 4000);
        BankAccount hesab2 = new BankAccount("Aysel", 3000);
        BankAccount hesab3 = new BankAccount("Zeynep", 4500);

        hesab1.showInfo();
        hesab2.showInfo();
        hesab3.showInfo();

        System.out.println("Pul kocurmesi: ");
        hesab1.transfer(hesab2, 400);
        System.out.println("\nKocurmeden sonra: ");
        hesab1.showInfo();
        hesab2.showInfo();
    }
}
