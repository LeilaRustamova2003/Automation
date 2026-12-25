package sinifler.tapsiriq7;

public class Main {

    public static void main(String[] args) {
        System.out.println(Config.BASE_URL);
        System.out.println(Config.TIMEOUT);
        System.out.println(Config.ADMIN_EMAIL);

        System.out.println(TestData.randomEmail(1));
        System.out.println(TestData.randomEmail(25));
        System.out.println(TestData.randomEmail(100));
    }
}
