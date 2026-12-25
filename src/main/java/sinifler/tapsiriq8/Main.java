package sinifler.tapsiriq8;

public class Main {
    public static void main(String[] args) {

        LoginForm form1 = new LoginForm("", "12345678");
        LoginForm form2 = new LoginForm("leilaexample.com", "12345678");
        LoginForm form3 = new LoginForm("leila@example.com", "123");
        LoginForm form4 = new LoginForm("leila@example.com", "12345678");

        System.out.println("Form 1: " + form1.validate());
        System.out.println("Form 2: " + form2.validate());
        System.out.println("Form 3: " + form3.validate());
        System.out.println("Form 4: " + form4.validate());
    }
}
