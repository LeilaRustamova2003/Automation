package sinifler.tapsiriq3;
//Tapşırıq 3: BankAccount-u genişləndirin: transfer(BankAccount to, double
//amount) metodu, hər hesaba avtomatik nömrə (static sayğac ilə: AZ0001, AZ0002...).
public class BankAccount {
    String owner;
    double balance;
    String accountNumber;


    static int saygac = 0;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;

        saygac++;
        accountNumber = String.format("AZ%04d", saygac);
    }

    public void transfer(BankAccount to, double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            to.balance += amount;

            System.out.println(amount + " AZN kocuruldu.");
        } else {
            System.out.println("Emeliyyat ugursuz oldu. Balans kifayet deyil");
        }
    }
    public void showInfo() {
        System.out.println("Owner: " + owner);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance + " AZN");
        System.out.println("------------------------");
    }
}
