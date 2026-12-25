package sinifler.tapsiriq5;

public class Main {
    public static void main(String[] args) {

        Bug bug1 = new Bug("Login islemir", "CRITICAL");
        Bug bug2 = new Bug("Button rengi sehvdir", "MINOR");

        bug1.assignTo("Amine");
        bug2.assignTo("Leyla");

        bug1.resolve();
        bug1.reopen();

        bug2.reopen();

        bug1.showInfo();
        bug2.showInfo();
    }
}
