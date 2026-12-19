package sertoperatorlari;

public class PraktikaA {
    public static void main(String[] args) {

       //1
        int x = 7;
        if (x % 2 == 0) System.out.println("Cüt");
        else System.out.println("Tək");

        //2
        int a = 10;
        if (a > 5)
            if (a > 20) System.out.println("X");
            else System.out.println("Y");


        //3)
        int n = 3;
        switch (n) {
            case 1: System.out.print("A");
            case 3: System.out.print("B");
            case 4: System.out.print("C"); break;
            default: System.out.print("D");
        }
        System.out.println("\n");


        //4)
        String s = "QA";
        if (s.length() > 2 || s.startsWith("Q")) System.out.println("Bəli");
        else System.out.println("Xeyr");


        //5)
        int x1 = 5;
        if (x1 > 10) System.out.println("A");
        System.out.println("B");


        //6)
        boolean flag = false;
        if (flag = true) System.out.println("İcra olundu");
        else System.out.println("Yox");


        //7)
        int m = 9;
        String r = switch (m) {
            case 12, 1, 2 -> "Qış";
            case 3, 4, 5 -> "Yaz";
            case 6, 7, 8 -> "Yay";
            default -> "Payız";
        };
        System.out.println(r);


        //8)
        int s1 = 0;
        switch (s1) {
            default: System.out.print("D");
            case 1: System.out.print("1");
        }
        System.out.println("\n");


        //9)
        int score = 95;
        if (score >= 51) System.out.println("Keçdi");
        else if (score >= 91) System.out.println("Əla");


        //10)
        String role = null;
        if (role != null && role.equals("admin")) System.out.println("Admin");
        else System.out.println("Qonaq");
    }
}
